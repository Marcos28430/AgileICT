(function () {
    function setupModal() {
        var modal = document.getElementById("app-modal");
        if (!modal) {
            return;
        }

        var overlay = document.getElementById("modal-overlay");
        var panel = document.getElementById("modal-panel");
        var closeButton = document.getElementById("modal-close");
        var modalTitle = document.getElementById("modal-title");
        var modalBody = document.getElementById("modal-body");

        if (!overlay || !panel || !closeButton || !modalTitle || !modalBody) {
            return;
        }

        var isOpen = false;

        function renderBody(data) {
            var id = data.id || "N/A";
            var group = data.group || "Sin categoria";
            var description = data.description || "Este elemento no tiene descripcion adicional.";

            modalBody.innerHTML =
                "<p><span class='font-semibold text-slate-700'>ID:</span> " + id + "</p>" +
                "<p><span class='font-semibold text-slate-700'>Grupo:</span> " + group + "</p>" +
                "<p class='pt-2 text-slate-600'>" + description + "</p>";
        }

        function openModal(data) {
            if (isOpen) {
                return;
            }

            isOpen = true;
            modalTitle.textContent = data.name || "Detalle del item";
            renderBody(data);

            modal.classList.remove("hidden");
            document.body.classList.add("overflow-hidden");

            requestAnimationFrame(function () {
                overlay.classList.remove("opacity-0");
                overlay.classList.add("opacity-100");
                panel.classList.remove("opacity-0", "scale-95");
                panel.classList.add("opacity-100", "scale-100");
            });
        }

        function closeModal() {
            if (!isOpen) {
                return;
            }

            isOpen = false;
            overlay.classList.remove("opacity-100");
            overlay.classList.add("opacity-0");
            panel.classList.remove("opacity-100", "scale-100");
            panel.classList.add("opacity-0", "scale-95");

            window.setTimeout(function () {
                modal.classList.add("hidden");
                document.body.classList.remove("overflow-hidden");
            }, 220);
        }

        document.addEventListener("click", function (event) {
            var trigger = event.target.closest(".js-open-modal");
            if (trigger) {
                event.preventDefault();
                openModal(trigger.dataset);
                return;
            }

            if (event.target === overlay || event.target.closest("#modal-close")) {
                closeModal();
            }
        });

        document.addEventListener("keydown", function (event) {
            if (event.key === "Escape") {
                closeModal();
            }
        });

        closeButton.addEventListener("click", closeModal);
    }

    if (document.readyState === "loading") {
        document.addEventListener("DOMContentLoaded", setupModal);
    } else {
        setupModal();
    }
})();
