async function loadRevenue() {

    const response =
        await fetch(
            "http://localhost:8080/api/report/revenue"
        );

    const data =
        await response.json();

    document.getElementById(
        "revenue"
    ).innerHTML =
        data.totalRevenue;
}