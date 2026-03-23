# 📱 Android Project — Modern Architecture + TDD + Supabase

This document defines the technical, architectural, and methodological guidelines for the project. Its goal is to maintain consistency, quality, and scalability throughout development.

---

## 🚀 Main Technologies

| Area | Technology | Reason |
|------|------------|--------|
| IDE | **Android Studio** | Official environment, full support |
| UI | **Jetpack Compose** | Declarative, modern, testable |
| Language | **Kotlin** | Idiomatic, safe, coroutines |
| Backend | **Supabase** | SQL + Auth + managed APIs |
| Authentication | **Supabase Auth + Google** | Fast and secure login |
| Unit Tests | **JUnit + MockK + coroutines-test** | Isolation and reliability |
| E2E Tests | **Appium** | Real flow validation |
| Methodology | **TDD** | Quality from the start |

---

## 🧱 Project Architecture

The project follows a clean architecture based on **three layers**:

### **1. Presentation**
- Jetpack Compose for UI.
- ViewModels with immutable states (`UiState`).
- Unidirectional event handling.
- `testTags` to support Appium automation.

### **2. Domain**
- Pure Kotlin use cases.
- No Android dependencies.
- Centralized business logic.
- 100% testable.

### **3. Data**
- Repository interfaces.
- Implementations connected to Supabase.
- Mappers between DTO ↔ Domain.
- Easy to mock in tests.

### **4. Auth**
- Dedicated use case for login/logout.
- `AuthRepository` integrated with Supabase Auth (Google).

---

## 🧪 TDD Workflow

### **1. Red**
Write a failing test.

### **2. Green**
Implement the minimum required to make it pass.

### **3. Refactor**
Improve the code while keeping tests green.

---

## 🧪 Testing Strategy

### **Unit Tests**
- JUnit + MockK.
- ViewModel tests without touching Supabase.
- Pure UseCase tests.
- Use of `runTest` and `TestDispatcher`.

### **Integration Tests**
- Repositories tested against a Supabase stub/fake.
- Validation of serialization, errors, and real flows.

### **E2E Tests (Appium)**
Critical flows:
- Google login.
- Home (list data).
- Create/edit items.
- Logout and session expiration.

---

## 🧩 Recommended Vertical Slices

1. **Google Login**
2. **Home** (data listing)
3. **Create/Edit items**
4. **Session management**
5. **Error handling and UX**

---

## 🛠️ Implementation Notes

- Add `testTag()` to every relevant Compose element.
- Repositories must be easily replaceable with mocks.
- Avoid logic inside UI.
- Keep use cases small and focused.
- CI with separate jobs:
  - Unit tests.
  - E2E tests.

---

## 📂 Suggested Project Structure

/app
  /data
    /auth
      AuthRepositoryImpl.kt
      SupabaseAuthService.kt
    /remote
      SupabaseClientProvider.kt
      dto/
      mapper/
    /repository
      AuthRepositoryImpl.kt
      ItemRepositoryImpl.kt

  /domain
    /model
      User.kt
      Item.kt
    /repository
      AuthRepository.kt
      ItemRepository.kt
    /usecase
      LoginWithGoogleUseCase.kt
      LogoutUseCase.kt
      GetItemsUseCase.kt
      CreateItemUseCase.kt
      UpdateItemUseCase.kt

  /presentation
    /login
      LoginScreen.kt
      LoginViewModel.kt
      LoginUiState.kt
    /home
      HomeScreen.kt
      HomeViewModel.kt
      HomeUiState.kt
    /edit
      EditScreen.kt
      EditViewModel.kt
      EditUiState.kt
    /components
      CommonButton.kt
      LoadingView.kt

  /core
    /ui
      theme/
      components/
    /utils
      Result.kt
      ErrorMapper.kt

  /tests
    /unit
      /domain
      /presentation
      /data
    /integration
      SupabaseFake.kt
      RepositoryIntegrationTests.kt
    /e2e
      appium/
      login_flow_test.py
      create_item_test.py


---

## 📌 Final Goal

Build a modern, scalable, and maintainable Android application with a strong quality foundation thanks to TDD, clean architecture, and a robust backend powered by Supabase.
