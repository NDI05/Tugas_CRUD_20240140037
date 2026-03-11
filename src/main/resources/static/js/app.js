/**
 * KTP CRUD Application - JavaScript (jQuery Ajax)
 * All CRUD operations without page refresh
 */

const API_URL = '/ktp';

// ============================================
// Document Ready
// ============================================
$(document).ready(function () {
    loadKtpData();

    $('#ktp-form').on('submit', function (e) {
        e.preventDefault();
        handleFormSubmit();
    });

    $('#nomorKtp').on('input', function () {
        this.value = this.value.replace(/[^0-9]/g, '');
    });
});

// ============================================
// CRUD Operations
// ============================================

function loadKtpData() {
    showLoading();

    $.ajax({
        url: API_URL,
        type: 'GET',
        dataType: 'json',
        success: function (response) {
            hideLoading();
            if (response.success) {
                renderTable(response.data);
                $('#total-data').text(response.data.length + ' data');
            } else {
                showToast('error', response.message || 'Gagal memuat data');
            }
        },
        error: function (xhr) {
            hideLoading();
            handleAjaxError(xhr, 'Gagal memuat data KTP');
        }
    });
}

function handleFormSubmit() {
    const editId = $('#edit-id').val();
    const data = {
        nomorKtp: $('#nomorKtp').val().trim(),
        namaLengkap: $('#namaLengkap').val().trim(),
        alamat: $('#alamat').val().trim(),
        tanggalLahir: $('#tanggalLahir').val(),
        jenisKelamin: $('#jenisKelamin').val()
    };

    if (!validateForm(data)) return;

    if (editId) {
        updateKtp(editId, data);
    } else {
        createKtp(data);
    }
}

function createKtp(data) {
    showLoading();

    $.ajax({
        url: API_URL,
        type: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(data),
        success: function (response) {
            hideLoading();
            if (response.success) {
                showToast('success', 'Data KTP berhasil ditambahkan');
                resetForm();
                loadKtpData();
            } else {
                showToast('error', response.message);
            }
        },
        error: function (xhr) {
            hideLoading();
            handleAjaxError(xhr, 'Gagal menambahkan data KTP');
        }
    });
}

function updateKtp(id, data) {
    showLoading();

    $.ajax({
        url: API_URL + '/' + id,
        type: 'PUT',
        contentType: 'application/json',
        data: JSON.stringify(data),
        success: function (response) {
            hideLoading();
            if (response.success) {
                showToast('success', 'Data KTP berhasil diperbarui');
                resetForm();
                loadKtpData();
            } else {
                showToast('error', response.message);
            }
        },
        error: function (xhr) {
            hideLoading();
            handleAjaxError(xhr, 'Gagal memperbarui data KTP');
        }
    });
}

function deleteKtp(id) {
    showLoading();
    closeDeleteModal();

    $.ajax({
        url: API_URL + '/' + id,
        type: 'DELETE',
        success: function (response) {
            hideLoading();
            if (response.success) {
                showToast('success', 'Data KTP berhasil dihapus');
                loadKtpData();
            } else {
                showToast('error', response.message);
            }
        },
        error: function (xhr) {
            hideLoading();
            handleAjaxError(xhr, 'Gagal menghapus data KTP');
        }
    });
}

// ============================================
// UI Functions
// ============================================

function renderTable(data) {
    const tbody = $('#ktp-table-body');
    tbody.empty();

    if (!data || data.length === 0) {
        tbody.html(`
            <tr class="empty-row">
                <td colspan="7">
                    <div class="empty-state">
                        <i data-lucide="inbox" class="icon icon-empty"></i>
                        <p>Belum ada data KTP</p>
                        <span>Tambahkan data pertama melalui form di atas</span>
                    </div>
                </td>
            </tr>
        `);
        lucide.createIcons();
        return;
    }

    data.forEach(function (ktp, index) {
        const formattedDate = formatDate(ktp.tanggalLahir);

        const row = `
            <tr data-id="${ktp.id}">
                <td>${index + 1}</td>
                <td><span class="ktp-code">${ktp.nomorKtp}</span></td>
                <td><strong>${escapeHtml(ktp.namaLengkap)}</strong></td>
                <td>${escapeHtml(ktp.alamat)}</td>
                <td>${formattedDate}</td>
                <td><span class="gender-badge">${ktp.jenisKelamin}</span></td>
                <td>
                    <div class="action-buttons">
                        <button class="btn btn-edit btn-sm" onclick="editKtp(${ktp.id})" title="Edit">
                            <i data-lucide="pencil" class="icon icon-sm"></i> Edit
                        </button>
                        <button class="btn btn-delete btn-sm" onclick="confirmDelete(${ktp.id}, '${escapeHtml(ktp.namaLengkap)}')" title="Hapus">
                            <i data-lucide="trash-2" class="icon icon-sm"></i> Hapus
                        </button>
                    </div>
                </td>
            </tr>
        `;
        tbody.append(row);
    });

    lucide.createIcons();
}

function editKtp(id) {
    showLoading();

    $.ajax({
        url: API_URL + '/' + id,
        type: 'GET',
        dataType: 'json',
        success: function (response) {
            hideLoading();
            if (response.success) {
                const ktp = response.data;
                $('#edit-id').val(ktp.id);
                $('#nomorKtp').val(ktp.nomorKtp);
                $('#namaLengkap').val(ktp.namaLengkap);
                $('#alamat').val(ktp.alamat);
                $('#tanggalLahir').val(ktp.tanggalLahir);
                $('#jenisKelamin').val(ktp.jenisKelamin);

                $('#form-title').html('<i data-lucide="edit-3" class="icon icon-section"></i> Edit Data KTP');
                $('#btn-submit').html('<i data-lucide="save" class="icon icon-sm"></i> Update Data');
                $('#btn-cancel-edit').show();
                lucide.createIcons();

                $('#form-section').get(0).scrollIntoView({ behavior: 'smooth' });
                showToast('warning', 'Mode edit aktif');
            } else {
                showToast('error', response.message);
            }
        },
        error: function (xhr) {
            hideLoading();
            handleAjaxError(xhr, 'Gagal mengambil data KTP');
        }
    });
}

function cancelEdit() {
    resetForm();
}

function resetForm() {
    $('#ktp-form')[0].reset();
    $('#edit-id').val('');
    $('#form-title').html('<i data-lucide="plus-circle" class="icon icon-section"></i> Tambah Data KTP');
    $('#btn-submit').html('<i data-lucide="save" class="icon icon-sm"></i> Simpan Data');
    $('#btn-cancel-edit').hide();
    lucide.createIcons();
}

function confirmDelete(id, nama) {
    $('#delete-detail').text(nama);
    $('#delete-modal').fadeIn(150);
    $('#btn-confirm-delete').off('click').on('click', function () {
        deleteKtp(id);
    });
}

function closeDeleteModal() {
    $('#delete-modal').fadeOut(150);
}

// ============================================
// Toast Notification
// ============================================

function showToast(type, message) {
    const iconMap = {
        success: 'check-circle',
        error: 'x-circle',
        warning: 'alert-circle'
    };

    const toastId = 'toast-' + Date.now();
    const toast = $(`
        <div class="toast toast-${type}" id="${toastId}">
            <i data-lucide="${iconMap[type]}" class="icon"></i>
            <span>${message}</span>
            <button class="toast-close" onclick="removeToast('${toastId}')">
                <i data-lucide="x" class="icon icon-sm"></i>
            </button>
        </div>
    `);

    $('#toast-container').append(toast);
    lucide.createIcons();

    setTimeout(function () {
        removeToast(toastId);
    }, 3500);
}

function removeToast(id) {
    const toast = $('#' + id);
    if (toast.length) {
        toast.addClass('removing');
        setTimeout(function () {
            toast.remove();
        }, 250);
    }
}

// ============================================
// Helpers
// ============================================

function validateForm(data) {
    if (!data.nomorKtp || data.nomorKtp.length !== 16) {
        showToast('error', 'Nomor KTP harus terdiri dari 16 digit angka');
        $('#nomorKtp').focus();
        return false;
    }
    if (!/^\d{16}$/.test(data.nomorKtp)) {
        showToast('error', 'Nomor KTP hanya boleh berisi angka');
        $('#nomorKtp').focus();
        return false;
    }
    if (!data.namaLengkap) {
        showToast('error', 'Nama lengkap tidak boleh kosong');
        $('#namaLengkap').focus();
        return false;
    }
    if (!data.alamat) {
        showToast('error', 'Alamat tidak boleh kosong');
        $('#alamat').focus();
        return false;
    }
    if (!data.tanggalLahir) {
        showToast('error', 'Tanggal lahir harus diisi');
        $('#tanggalLahir').focus();
        return false;
    }
    if (!data.jenisKelamin) {
        showToast('error', 'Jenis kelamin harus dipilih');
        $('#jenisKelamin').focus();
        return false;
    }
    return true;
}

function formatDate(dateStr) {
    if (!dateStr) return '-';
    const parts = dateStr.split('-');
    if (parts.length !== 3) return dateStr;
    return parts[2] + '/' + parts[1] + '/' + parts[0];
}

function escapeHtml(text) {
    if (!text) return '';
    const div = document.createElement('div');
    div.appendChild(document.createTextNode(text));
    return div.innerHTML;
}

function handleAjaxError(xhr, defaultMessage) {
    let message = defaultMessage;
    try {
        const response = JSON.parse(xhr.responseText);
        if (response.message) {
            message = response.message;
        }
        if (response.data && typeof response.data === 'object') {
            const errors = Object.values(response.data).join(', ');
            if (errors) message += ': ' + errors;
        }
    } catch (e) { /* use default */ }
    showToast('error', message);
}

function showLoading() {
    $('#loading-overlay').fadeIn(80);
}

function hideLoading() {
    $('#loading-overlay').fadeOut(80);
}

$(document).on('click', '.modal-overlay', function (e) {
    if ($(e.target).hasClass('modal-overlay')) {
        closeDeleteModal();
    }
});

$(document).on('keydown', function (e) {
    if (e.key === 'Escape') closeDeleteModal();
});
