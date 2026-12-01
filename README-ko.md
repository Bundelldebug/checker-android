<div align="center">

<img src="docs/images/icon.png" width="96" alt="체커 아이콘">

# 체커 (Checker)

**리퀴드 글래스 기반 구독 · 고정지출 캘린더 · 실시간 환율 알림 앱**

Java · Android 8.0+ · AGSL Liquid Glass · 실시간 환율 반영 · SAF 동기화

[![최신 버전](https://img.shields.io/github/v/release/Bundelldebug/checker-android?label=%EC%B5%9C%EC%8B%A0%20%EB%B2%84%EC%A0%84)](https://github.com/Bundelldebug/checker-android/releases/latest)
[![다운로드 수](https://img.shields.io/github/downloads/Bundelldebug/checker-android/total?label=%EB%8B%A4%EC%9A%B4%EB%A1%9C%EB%93%9C)](https://github.com/Bundelldebug/checker-android/releases)
[![라이선스](https://img.shields.io/github/license/Bundelldebug/checker-android?label=%EB%9D%BC%EC%9D%B4%EC%84%A0%EC%8A%A4)](LICENSE)

[**APK 다운로드**](https://github.com/Bundelldebug/checker-android/releases/latest) · [모든 릴리스](https://github.com/Bundelldebug/checker-android/releases) · [English](README.md)

<table>
<tr>
<td width="25%"><img src="docs/images/phone-home.png" alt="체커 홈"></td>
<td width="25%"><img src="docs/images/phone-calendar.png" alt="결제 캘린더"></td>
<td width="25%"><img src="docs/images/phone-stats.png" alt="지출 통계"></td>
<td width="25%"><img src="docs/images/foldable-dark.png" alt="폴더블 다크 모드"></td>
</tr>
<tr>
<td align="center">홈 · 환율 요약</td>
<td align="center">결제 캘린더</td>
<td align="center">6개월 지출 추이</td>
<td align="center">폴더블 다크 화면</td>
</tr>
</table>

</div>

> 위 이미지는 Robolectric UI 테스트에서 예시 구독 항목(`Netflix`, `Spotify`, `ChatGPT Plus` 등)으로 렌더링한 화면입니다. 실기기 알람 및 홈 화면 위젯 배치는 아직 확인하지 못했습니다.

## 차례

[주요 기능](#주요-기능) · [홈 화면 위젯](#홈-화면-위젯) · [설치](#설치) · [개인정보와 네트워크](#개인정보와-네트워크) · [알려진 제한](#알려진-제한) · [빌드](#빌드)

## 주요 기능

- **유연한 결제 주기 및 다중 통화**: 매월/매년/매주 및 `N일마다` 주기를 지원하며 `USD`/`JPY`/`EUR` 실시간 환율을 자동 반영해 원화 합계를 계산합니다.
- **캘린더 & 지출 통계**: 월간 결제 일정 점 표시, 당일/예정 결제 확인, 6개월 지출 추이 막대 그래프 및 카테고리별 비중을 제공합니다.
- **결제 알림 및 SAF 실시간 동기화**: `AlarmManager` 기반 결제일 알림과 Android SAF 폴더 자동 JSON 동기화(크기·개수·비정상 값 검증 포함)를 지원합니다.
- **적응형 리퀴드 글래스**: 드래그 굴절 렌즈가 적용된 플로팅 독, 폴더블 레일 및 태블릿 사이드바([미리보기](docs/images/tablet-sidebar.png))를 지원합니다.

## 홈 화면 위젯

<table>
<tr>
<td width="50%"><img src="docs/images/widget-checker-light.png" alt="체커 클리어 글래스 위젯 라이트"></td>
<td width="50%"><img src="docs/images/widget-checker-dark.png" alt="체커 클리어 글래스 위젯 다크"></td>
</tr>
<tr>
<td align="center">클리어 리퀴드 글래스 위젯 (라이트)</td>
<td align="center">클리어 리퀴드 글래스 위젯 (다크)</td>
</tr>
</table>

이번 달 예정 지출, 남은 결제 건수, 다가오는 결제 D-day 3건을 홈 화면에서 바로 확인할 수 있습니다.

## 설치

**요구 사양:** Android 8.0 (API 26) 이상

1. [최신 릴리스](https://github.com/Bundelldebug/checker-android/releases/latest)에서 `Checker_Android.apk`를 받아 설치합니다(또는 **스테이트** 앱에서 설치).
2. 알 수 없는 출처 앱 설치 안내가 나타나면 허용해 주세요.

> **자체 서명 APK입니다.** Play 프로텍트 확인 창이 뜰 수 있습니다.

## 개인정보와 네트워크

- **기기 내 보관**: 모든 구독 내역과 결제 기록은 기기 내부 또는 사용자가 지정한 SAF 폴더에만 저장됩니다.
- **보안 네트워크**: 실시간 환율 조회(`256 KB` 상한, 리다이렉트 차단) 외에는 네트워크를 쓰지 않으며 `allowBackup=false`와 HTTPS 전용 설정이 적용되어 있습니다.

## 알려진 제한

- Robolectric 테스트(`OK (7 tests)`) 및 위젯 렌더링을 통과했으나 **실기기 알람, SAF 클라우드 연동 및 런처 위젯 동작은 확인하지 못했습니다.**
- 버그 제보는 [Issues](https://github.com/Bundelldebug/checker-android/issues)에 남겨 주세요.

## 빌드

JDK 21 및 Android SDK Build-Tools 35(`aapt2`, `d8`, `zipalign`, `apksigner`)가 필요합니다.

```powershell
powershell -ExecutionPolicy Bypass -File build.ps1
```

빌드 후 `dist/Checker_Android.apk`가 생성됩니다.

## 라이선스

[MIT License](LICENSE)

삼성전자, Apple Inc. 또는 스크린샷 내 구독 서비스와 무관한 개인 오픈소스 프로젝트입니다.
