const API = "http://localhost:8080/api";

function addProduct() {
    const product = {
        name: document.getElementById("name").value,
        price: document.getElementById("price").value,
        description: document.getElementById("desc").value
    };

    fetch(API, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(product)
    })
    .then(res => res.json())
    .then(() => {
        loadProducts();
    });
}

function loadProducts() {
    fetch(API + "/product")
        .then(res => res.json())
        .then(data => {
            let list = document.getElementById("list");
            list.innerHTML = "";
            data.forEach(p => {
                const li = document.createElement("li");
                li.innerHTML = `
                    ${p.name} - ₹${p.price}
                    <button onclick="deleteProduct(${p.id})">Delete</button>
                `;
                list.appendChild(li);
            });
        });
}

function deleteProduct(id) {
    fetch(`${API}/${id}`, {
        method: "DELETE"
    })
    .then(() => {
        loadProducts(); 
    });
}

loadProducts();
