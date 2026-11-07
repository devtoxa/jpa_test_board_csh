const joinButton = document.querySelector("#btnJoin");

if (joinButton) {
    joinButton.addEventListener("click", event => {
        fetch("/user", {
            method: "POST", headers: {
                "Content-Type": "application/json"
            }, body: JSON.stringify({
                userId: document.querySelector("#userId").value,
                password: document.querySelector("#password").value,
                email: document.querySelector("#email").value
            })
        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("회원가입 실패 : " + resp.status);
                }
                return resp.text();
            })
            .then(data => {
                if (data === "success") {
                    alert("회원 가입을 축하합니다");
                    location.href = "/boards";
                } else if (data === "already") {
                    alert("이미 존재하는 아이디입니다.");
                } else {
                    alert("회원 가입실패");
                }
            })
            .catch(error => {
                alert(error.message);
            });
    });
}


const updateButton = document.querySelector("#btnUpdate");

if (updateButton) {
    updateButton.addEventListener("click", event => {
        const password = document.querySelector("#password").value;

        if (!password) {
            alert("수정할 비밀번호를 입력하세요");
            return;
        }

        if (password !== document.querySelector("#pwd_check").value) {
            alert("비밀번호 확인이 일치하지 않습니다");
            return;
        }

        fetch("/user", {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                userId: document.querySelector("#userId").value,
                password: password,
                email: document.querySelector("#email").value
            })
        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("회원 정보 수정 실패 : " + resp.status);
                }
                return resp.text();
            })
            .then(data => {
                if (data === "success") {
                    alert("회원 정보 수정 완료");
                    location.href = "/boards";
                }
            })
            .catch(error => {
                alert(error.message);
            });
    });
}
