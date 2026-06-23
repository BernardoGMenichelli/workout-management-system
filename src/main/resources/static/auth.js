(function() {
    const authHeader = localStorage.getItem("authHeader");
    if (!authHeader) {
        window.location.replace("login.html");
    }
})();