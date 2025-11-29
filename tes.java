function createFlyingPhoto() {
    const photo = document.createElement("img");
    photo.src = "foto_stiker.png"; // GANTI DENGAN FOTO KAMU
    photo.classList.add("flying-photo");

    // posisi random
    photo.style.left = Math.random() * window.innerWidth + "px";
    photo.style.top = window.innerHeight + "px";

    document.body.appendChild(photo);

    setTimeout(() => photo.remove(), 7000);
}

setInterval(createFlyingPhoto, 1000); // muncul setiap 1 detik
