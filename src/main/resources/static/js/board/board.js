const createButton = document.querySelector("#create-btn");

if (createButton) {
    createButton.addEventListener("click", event => {
        fetch("/board", {
            method: "post",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                title: document.querySelector("#title").value,
                content: document.querySelector("#content").value
            })
        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("등록 실패 : " + resp.status);
                }
                alert("등록이 완료 되었습니다.");
                location.replace("/boards");
            })
            .catch(error => {
                console.error(error);
                alert(error.message);
            });
    });
}
