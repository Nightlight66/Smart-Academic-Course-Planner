% course(Kode, Topik, SKS, Semester) 
course(if101, programming, 3, 1).
course(if201, programming, 3, 2).
course(if205, database, 3, 2).
course(if202, ai, 3, 2).
course(if301, ai, 3, 3).

% prereq(Matkul, Syarat)
prereq(if201, if101).
prereq(if205, if101).
prereq(if202, if101).
prereq(if301, if201).

% schedule(Kode, Hari, JamMulai, JamSelesai)
schedule(if101, selasa, 8, 10).
schedule(if201, senin, 8, 10).
schedule(if205, senin, 9, 11).
schedule(if202, kamis, 13, 15).
schedule(if301, rabu, 10, 12).

student_status(mhs01, active).
student_status(mhs02, inactive).

student_semester(mhs01, 2).

passed(mhs01, if101).

study_program(mhs01, programming).
study_program(mhs01, ai).

% Deteksi bentrok jadwal antara dua mata kuliah berbeda
conflict(C1, C2) :-
    C1 \= C2,
    schedule(C1, Day, S1, E1),
    schedule(C2, Day, S2, E2),
    S1 < E2,
    S2 < E1.

% Penelusuran prasyarat langsung maupun bertingkat (Rekursif + Anti-Siklus)
has_prereq(C, P) :-
    has_prereq_walk(C, P, [C]).

has_prereq_walk(C, P, _) :-
    prereq(C, P).
has_prereq_walk(C, P, Visited) :-
    prereq(C, Mid),
    \+ member(Mid, Visited),
    has_prereq_walk(Mid, P, [Mid|Visited]).

% Validasi kelayakan pengambilan mata kuliah (Multi-kondisi)
eligible_course(S, C) :-
    student_status(S, active),
    student_semester(S, Sem),
    course(C, _, _, Sem),
    \+ passed(S, C),
    \+ (has_prereq(C, P), \+ passed(S, P)).

% Rekomendasi mata kuliah layak dan sesuai minat (Multi-solusi / Backtracking)
recommend_course(S, C) :-
    eligible_course(S, C),
    course(C, Topic, _, _),
    study_program(S, Topic).