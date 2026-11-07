const deleteButton = document.querySelector("#btnDelete");

if (deleteButton) {
    deleteButton.addEventListener("click", event => {

        if (!confirm("정말 삭제할까요?")) {
            return;
        }

        fetch("/board/"+document.getElementById("id").value, {
            method: "DELETE"

        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("삭제 실패 : " + resp.status);
                }
                return resp.text();
            })
            .then(data => {
                alert(data + "번 삭제 성공");
                location.href = "/boards";
            })
            .catch(error => {
                alert(error.message);
            });
    });
}
