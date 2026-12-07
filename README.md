# MyPlugin

Paper 1.21.x용 마인크래프트 플러그인 기본 뼈대입니다. (Java 21)

## 빌드

```bash
./gradlew build
```

결과물: `build/libs/MyPlugin-1.0.0.jar` → 서버의 `plugins/` 폴더에 넣고 서버를 재시작하세요.

## 구조

- `src/main/java/io/github/nanotghi/myplugin/MyPlugin.java` — 메인 클래스 (onEnable / onDisable)
- `src/main/java/io/github/nanotghi/myplugin/command/HelloCommand.java` — 예제 명령어 `/hello`
- `src/main/resources/plugin.yml` — 플러그인 정보, 명령어·권한 등록
- `src/main/resources/config.yml` — 기본 설정 (MiniMessage 형식 메시지)

## 명령어

| 명령어 | 권한 | 설명 |
|---|---|---|
| `/hello` | `myplugin.hello` (기본 허용) | 인사 메시지 출력 |
