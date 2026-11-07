const loginButton = document.querySelector("#btnLogin");

if (loginButton) {
    loginButton.addEventListener("click", event => {
        fetch("/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                userId: document.querySelector("#userId").value,
                password: document.querySelector("#password").value
            })
        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("로그인 실패 : " + resp.status);
                }
                return resp.text();
            })
            .then(data => {
                if (data === "no") {
                    alert("회원이 아닙니다. 회원가입하세요");
                    location.href = "/user";
                } else if (data === "success") {
                    alert("로그인 성공");
                    location.href = "/boards";
                } else {
                    alert("비밀번호를 확인하세요");
                }
            })
            .catch(error => {
                alert(error.message);
            });
    });
}
