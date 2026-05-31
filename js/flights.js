async function loadFlights() {

    const response =
        await fetch(
            "http://localhost:8080/api/flight"
        );

    const flights =
        await response.json();

    let rows = "";

    flights.forEach(f => {

        rows += `
        <tr>
            <td>${f.flightNumber}</td>
            <td>${f.ticketPrice}</td>
            <td>${f.availableSeats}</td>
        </tr>
        `;
    });

    document.getElementById(
        "flightTable"
    ).innerHTML = rows;
}