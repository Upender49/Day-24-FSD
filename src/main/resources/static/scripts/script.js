async function main() {
    let data = await fetch("http://localhost:8080/students");
    if (!data.ok) {
        console.log("something wrong in fetch");
    }
    let students = await data.json();
    console.log(students);
    Render(students);
}

function Render(students) {
    let dom = "";
    students.forEach((student) => {
        dom += `
            <div class="col-md-4">
          <div class="card">
            <div class="card-body">
              <h3>${student.name}</h3>
              <p>
                age: ${student.age}
                <br />
                grade:${student.grade}
                <br />
                course: ${student.course}
                <br />
                email:${student.email}
                <br />
              </p>
            </div>
            <button class="btn btn-danger m-2" onclick="deletethis(${student.id})">Delete</button>
          </div>

        </div>
        `;
    });
    document.getElementById("students").innerHTML = dom;
}

async function deletethis(id) {
    let response = await fetch(`http://localhost:8080/students/${id}`, {
        method: "DELETE",
    });
    console.log(response);
    main();
}
async function senddetails(event) {
  //  event.preventDefault();
    let name = document.getElementById("name").value;
    let age = document.getElementById("age").value;
    let grade = document.getElementById("grade").value;
    let course = document.getElementById("course").value;
    let email = document.getElementById("email").value;
    let student = {
        name: name,
        age: age,
        grade: grade,
        course: course,
        email: email,
    };
    console.log(student);
    let response = await fetch("http://localhost:8080/students", {
        method: "POST",
        body: JSON.stringify(student),
        headers: { "content-type": "application/json" },
    });
    console.log(response);
    document.getElementById("age").value = "";
    document.getElementById("grade").value = "";
    document.getElementById("course").value = "";
}