async function pay() {

    const body = {

        bookingId:
            document.getElementById(
                "bookingId").value,

        paymentMethod:
            "UPI"
    };

    await fetch(
        "http://localhost:8080/api/payment",
        {
            method: "POST",

            headers: {
                "Content-Type":
                "application/json"
            },

            body:
                JSON.stringify(body)
        });

    document.getElementById(
        "status"
    ).innerHTML =
        "Payment Successful";
}