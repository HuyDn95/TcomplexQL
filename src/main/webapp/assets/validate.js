function validateForm() {
    let code = document.querySelector("[name='code']").value;
    let area = document.querySelector("[name='area']").value;
    let price = document.querySelector("[name='price']").value;

    let regex = /^[A-Z0-9]{3}-[A-Z0-9]{2}-[A-Z0-9]{2}$/;

    if (!regex.test(code)) {
        alert("Sai định dạng mã MB");
        return false;
    }

    if (area <= 20) {
        alert("Diện tích phải > 20");
        return false;
    }

    if (price <= 1000000) {
        alert("Giá phải > 1.000.000");
        return false;
    }

    return true;
}