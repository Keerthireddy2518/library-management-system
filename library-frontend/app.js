fetch("http://localhost:8080/api/dashboard")
    .then(res => res.json())
    .then(data => {

        document.getElementById("totalBooks").innerText = data.totalBooks;
        document.getElementById("totalMembers").innerText = data.totalMembers;
        document.getElementById("issuedBooks").innerText = data.issuedBooks;
        document.getElementById("totalFine").innerText = data.totalFine;

    })
    .catch(err => console.log("Error:", err));