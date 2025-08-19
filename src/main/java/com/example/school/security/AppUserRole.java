// package com.example.school.security;

// import java.util.Set;

// import com.google.common.collect.Sets;

// import static com.example.school.security.AppUserPermission.*;


// public enum AppUserRole {
//     STUDENT(Sets.newHashSet()),
//     // ADMIN(Sets.newHashSet(AppUserPermission.COURSE_READ));
//     ADMIN(Sets.newHashSet(COURSE_READ, COURSE_WRITE, STUDENT_READ, STUDENT_WRITE));

//     private final Set<AppUserPermission> permissions;

//     private AppUserRole(Set<AppUserPermission> permissions) {
//         this.permissions = permissions;
//     }

//     public Set<AppUserPermission> getPermissions() {
//         return permissions;
//     }

// }
