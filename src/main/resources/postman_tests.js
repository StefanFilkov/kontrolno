pm.test("Отговорът трябва да връща статус код 200", function () {
    pm.response.to.have.status(200);
});

pm.test("Отговорът трябва да съдържа поле id = 5", function () {
    var jsonData = xml2Json(pm.response.text());
    pm.expect(jsonData.task.id).to.eq("5");
});

pm.test("Отговорът трябва да съдържа поле 'description'", function () {
    var jsonData = xml2Json(pm.response.text());
    pm.expect(jsonData.task).to.have.property("description");
});

pm.test("Отговорът трябва да съдържа 5 задачи", function () {
    var jsonData = xml2Json(pm.response.text());
    pm.expect(jsonData.tasks.task.length).to.eql(5);
});