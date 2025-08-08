document.addEventListener("DOMContentLoaded", () => {
  // =======================
  // 1. Menú hamburguesa
  // =======================
  const menuToggle = document.getElementById('menu-toggle');
  const menuPanel = document.getElementById('menu-panel');
  const card1 = document.getElementById('card-like1');
  const card2 = document.getElementById('card-like2');
  const altitudLi = document.getElementById('altitudLi');
  const velocidadLi = document.getElementById('velocidadLi');

  menuToggle.addEventListener('click', () => {
    menuPanel.classList.toggle('d-none');
  });

  window.toggleInfo = function(tipo) {
    if (tipo === 'ubicacion') {
      card1.classList.add('d-none');
      altitudLi.classList.remove('d-none');
      velocidadLi.classList.remove('d-none');
    } else if (tipo === 'altitud') {
      card1.classList.remove('d-none');
      altitudLi.classList.toggle('d-none');
    } else if (tipo === 'velocidad') {
      card1.classList.remove('d-none');
      velocidadLi.classList.toggle('d-none');
    } else if (tipo === 'estado') {
      card2.classList.toggle('d-none');
    }
  };

  // =======================
  // 2. Mapa Leaflet
  // =======================
  const map = L.map('map').setView([19.4326, -99.1332], 15); // Ejemplo: CDMX
  L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
    attribution: '&copy; OpenStreetMap contributors'
  }).addTo(map);

  const vehiculoIcon = L.icon({
    iconUrl: '/public/img/vehiculo.png',
    iconSize: [40, 40],
    iconAnchor: [20, 20],
  });

  const marker = L.marker([19.4326, -99.1332], { icon: vehiculoIcon }).addTo(map);

  // =======================
  // 3. Movimiento con botones y teclado
  // =======================
  const buttons = {
    ArrowUp: document.getElementById("up"),
    ArrowDown: document.getElementById("down"),
    ArrowLeft: document.getElementById("left"),
    ArrowRight: document.getElementById("right"),
    x: document.getElementById("stop")
  };

  function pressButton(key) {
    const btn = buttons[key];
    if (!btn) return;
    btn.classList.add("pressed"); // Se resalta el botón
    setTimeout(() => btn.classList.remove("pressed"), 150); // Se elimina el resalto después de 150ms

    const movimiento = document.getElementById("movement");

    // Añadir efecto suave de desaparición antes de cambiar el texto
    movimiento.style.opacity = "0"; // Desaparece el texto
    setTimeout(() => {
      switch (key) {
        case "ArrowUp":
          movimiento.textContent = "Avanzando";
          break;
        case "ArrowDown":
          movimiento.textContent = "Retrocediendo";
          break;
        case "ArrowLeft":
          movimiento.textContent = "Girando izquierda";
          break;
        case "ArrowRight":
          movimiento.textContent = "Girando derecha";
          break;
        case "x":
          movimiento.textContent = "¡Detenido!";
          break;
      }
      movimiento.style.opacity = "1"; // Vuelve a aparecer con el nuevo texto
    }, 300); // Esto da tiempo para que desaparezca antes de cambiar el texto

    setTimeout(() => movimiento.textContent = "Detenido", 1000);
  }

  // Mapeo de eventos de teclado y ratón
  document.addEventListener("keydown", (e) => {
    const key = e.key.toLowerCase();
    if (buttons[e.key]) pressButton(e.key);
  });

  Object.values(buttons).forEach(btn => {
    btn.addEventListener("mousedown", () => {
      const key = Object.keys(buttons).find(k => buttons[k] === btn);
      pressButton(key);
    });
  });

  // =======================
  // 4. Switch Modo (Visual y funcional)
  // =======================
  const modeSwitch = document.getElementById("modeSwitch");
  const titulo = document.getElementById("modoTitulo"); // Asegúrate que este ID exista en tu HTML
  const panelControl = document.getElementById("panelControl"); // Panel de botones
  const panelEstado = document.getElementById("panelEstado");   // Panel de estado y sensores

  const controlBtns = document.getElementById("control-buttons"); // Botones de control

  if (modeSwitch) {
    modeSwitch.addEventListener("change", () => {
      const label = document.querySelector("label[for='modeSwitch']");
      const body = document.body;

      if (modeSwitch.checked) {
        // MODO REMOTO
        body.classList.remove("autonomo");
        body.classList.add("remoto");
        titulo.textContent = "Vehículo terrestre remoto";
        label.textContent = "Remoto";

        // Mostrar panel de control
        controlBtns.style.display = "flex"; // Muestra los botones
      } else {
        // MODO AUTÓNOMO
        body.classList.remove("remoto");
        body.classList.add("autonomo");
        titulo.textContent = "Vehículo terrestre autónomo";
        label.textContent = "Autónomo";

        // Ocultar panel de control
        controlBtns.style.display = "none"; // Oculta los botones
      }
    });
  }

  // =======================
  // 5. Datos GPS desde backend
  // =======================
  async function actualizarDatos() {
    try {
      const res = await fetch('/api/gps');
      if (!res.ok) return;

      const data = await res.json();
      const lat = parseFloat(data.latitud);
      const lon = parseFloat(data.longitud);

      document.getElementById("latitud").textContent = isNaN(lat) ? "..." : lat.toFixed(6);
      document.getElementById("longitud").textContent = isNaN(lon) ? "..." : lon.toFixed(6);
      document.getElementById("velocidad").textContent = data.velocidad || "...";

      marker.setLatLng([lat, lon]);
      map.panTo([lat, lon]);

    } catch (err) {
      console.error("Error al obtener datos GPS", err);
    }
  }

  setInterval(actualizarDatos, 2000);
  actualizarDatos();
});
