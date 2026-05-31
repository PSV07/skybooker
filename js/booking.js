async function bookFlight() {

    const body = {

        userId:
            document.getElementById(
                "userId").value,

        flightId:
            document.getElementById(
                "flightId").value,

        passengerName:
            document.getElementById(
                "name").value,

        age: 21,

        gender: "Male"
    };

    const response =
        await fetch(
            "http://localhost:8080/api/booking",
            {
                method: "POST",

                headers: {
                    "Content-Type":
                    "application/json"
                },

                body:
                    JSON.stringify(body)
            });

    const data =
        await response.json();

    document.getElementById(
        "result"
    ).innerHTML =
        "Booking Created";
}