import React from "react";

function StudentList({ students, onDelete }) {
  return (
    <div>
      <h3>Students</h3>
      {students.length === 0 ? (
        <p>No students found</p>
      ) : (
        <ul className="list">
          {students.map((s) => (
            <li key={s.id}>
              <div>
                <strong>{s.name}</strong> <br />
                {s.email} <br />
                {s.course}
              </div>
              <button onClick={() => onDelete(s.id)}>Delete</button>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}

export default StudentList;
