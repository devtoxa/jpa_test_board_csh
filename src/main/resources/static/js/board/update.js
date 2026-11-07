const updateButton = document.querySelector("#update-btn");

if (updateButton) {
    updateButton.addEventListener("click", event => {
        const id = document.querySelector("#id").value;

        fetch("/board/"+id, {
            method: "put",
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
                    throw new Error("수정 실패 : " + resp.status);
                }

                alert(id + "번 수정 성공");
                location.href = `/board/${id}`;
            })
            .catch(error => {
                alert(error.message);
            });
    });
}