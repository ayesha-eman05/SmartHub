# SmartHub – Android Assignments 2 and 3 (Java + XML)

An Android app that started with the common screens of Assignment 2 (Splash, Login, Register,
Forgot Password, Reset Password, Dashboard) and was **extended in Assignment 3** with adapters,
a data source, menus, tabs and a navigation drawer. Authentication is simulated locally (no backend).

## Demo credentials
| Email | Password |
|-------|----------|
| user@example.com | Pass@123 |

## Assignment 3 – newly implemented features
| Requirement | Where it is implemented |
|---|---|
| Custom adapter | `CourseAdapter.java` (ArrayAdapter subclass, row layout `item_course.xml`) on a ListView in the **Courses** tab |
| Default adapter | `ScheduleFragment.java` – `ArrayAdapter<String>` with `simple_list_item_1` on a ListView in the **Schedule** tab |
| Data source (internal) | `DatabaseHelper.java` – **SQLite** (create / read / update / delete); schedule data comes from a string-array resource (`arrays.xml`) |
| Options menu | Toolbar overflow menu: Help, About, Logout (`res/menu/main_menu.xml`, `DashboardActivity`) |
| Context menu | Long-press a course: Edit / Delete (`context_course.xml`, `CoursesFragment.onCreateContextMenu`) |
| Popup menu | Three-dot button on every course: View details / Mark completed (`popup_course.xml`, `PopupMenu`) |
| Tab navigation | `TabLayout` + `ViewPager2`: Home / Courses / Schedule (`MainPagerAdapter.java`) |
| Navigation drawer | `DrawerLayout` + `NavigationView` with user info header (`drawer_menu.xml`, `nav_header.xml`) |
| Click and menu handling | Every menu item, list row, FAB and dialog button has a handler |
| Assignment 2 features | Splash, Login, Register, Forgot/Reset Password and the dashboard module cards (now the **Home** tab) still work |

## Navigation flow
```
Splash -> Login -+-> Register -> Login
                 +-> Forgot Password -> Reset Password -> Login
                 +-> (valid login) -> Dashboard
                                         |- Tabs:   Home | Courses | Schedule
                                         |- Drawer: Home, Courses, Schedule, About, Logout
                                         |- Options menu: Help, About, Logout
                                         |- Courses tab: + (add), long-press (edit/delete), ⋮ (popup menu)
                                         +- Logout -> Login
```

## Run
Open the folder in Android Studio (Hedgehog or newer), set the Gradle JDK to 17, let Gradle sync,
and run on an emulator or device (API 24+).
