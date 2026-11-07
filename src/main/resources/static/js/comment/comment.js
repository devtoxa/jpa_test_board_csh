const boardId = document.getElementById("id").value;
// const loginId = document.getElementById("loginId").value;
const commentButton = document.getElementById("btnComment")

// 댓글 추가
if (commentButton) {
    commentButton.addEventListener("click", event => {

        if (document.querySelector("#msg").value == "") {
            alert("댓글 내용 입력하세요");
            return;
        }
        const id = document.querySelector("#id").value;
        const dataVal = {
            content: document.querySelector("#msg").value
        };

        fetch(`/comment/${id}`, {
            method: "POST", headers: {
                "Content-Type": "application/json"
            }, body: JSON.stringify(dataVal)
        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("댓글 추가 실패 : " + resp.status);
                }
                return resp.text();
            })
            .then(data => {
                document.querySelector("#msg").value = "";
                alert(data + "댓글 추가 성공");
                init();
            })
            .catch(error => {
                alert(error.message);
            });
    });

}

function init() {
    fetch(`/comment/${boardId}`, {
        method: "get"
    })
        .then(resp => {
            if (!resp.ok) {
                throw new Error("댓글보기 실패 : " + resp.status);
            }
            return resp.json();
        })
        .then(data => {
            const result = document.getElementById("result");
            result.replaceChildren();
            const comments = data.comments;
            console.log(comments);
            for (let i = 0; i < comments.length; i++) {
                let comment = document.createElement("div");
                let commentId = document.createElement("div");
                commentId.textContent = `[${comments[i].user.userId}] `;
                let commentRegdate = document.createElement("div");
                commentRegdate.textContent = comments[i].regdate;
                let commentContent = document.createElement("div");
                commentContent.textContent = comments[i].content;
                const loginId = document.getElementById("loginId").value;
                comment.appendChild(commentId);
                comment.appendChild(commentRegdate);
                comment.appendChild(commentContent);


                if (comments[i].user.userId == loginId + "") {
                    let deleteButton = document.createElement("button");
                    deleteButton.className="btn btn-danger";
                    deleteButton.textContent = "삭제";
                    deleteButton.addEventListener('click', function () {
                        fetch("/comment/" + comments[i].id, {
                            method: "DELETE"
                        })
                            .then(resp => {
                                if (!resp.ok) {
                                    throw new Error("삭제 실패 : " + resp.status);
                                }
                                return resp.text();
                            })
                            .then(data => {
                                // const d = JSON.parse(data);
                                alert(data + "번 삭제 성공");
                                init();
                            })
                            .catch(error => {
                                alert(error.message);
                            });
                    })
                    comment.appendChild(deleteButton);
                }
                let hr = document.createElement("hr");
                comment.appendChild(hr);
                result.appendChild(comment);

            }
            document.querySelector(".cntSpan").textContent = data.count;
        })
        .catch(error => {
            alert(error.message);
        });
}

const result = document.getElementById("result");
result.addEventListener("click", event => {
    const deleteButton = event.target.closest(".commDel");
    if (!deleteButton) {
        return;
    }
    event.preventDefault();
    const id = deleteButton.dataset.id;

    fetch("/comment/" + id, {
        method: "DELETE"
    })
        .then(resp => {
            if (!resp.ok) {
                throw new Error("삭제 실패 : " + resp.status);
            }
            return resp.text();
        })
        .then(data => {
            // console.log(data);
            const d = JSON.parse(data);
            alert(d.id + "번 삭제 성공");
            init();
        })
        .catch(error => {
            alert(error.message);
        });
});
init()