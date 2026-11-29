; jpackage org.allbinary.game
; jclass GameStrings extends Object
; jfield GameStrings PROCESS_TICK ON_GAME_INITIALIZED UPDATESURFACE ON_SET_DISPLAYABLE UNPAUSE TOGGLE_MENU SET_GAME_OVER GAME_STATE SET_GAME_STATE STOP_GAME_CANVAS_RUNNABLE_INTERFACE
Global GameStrings__sinit% = 0
Global GameStrings__sv_instance% = 0
Function GameStrings__sget_instance%()
    GameStrings__clinit()
    Return GameStrings__sv_instance
    Return 0
End Function
Function GameStrings__sset_instance%(v%)
    GameStrings__clinit()
    GameStrings__sv_instance = v
    Return v
    Return 0
End Function
Function GameStrings__clinit%()
    If (GameStrings__sinit <> 0) Then
        Return 0
    EndIf
    GameStrings__sinit = 1
    Object__clinit()
    GameStrings__sv_instance = GameStrings__new_0()
    Return 0
    Return 0
End Function
Function GameStrings__initFields%(this%)
    GameStrings__uset_PROCESS_TICK(this, jr_str(jls_8bc7c5d6680eb3a0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStrings__uset_ON_GAME_INITIALIZED(this, jr_str(jls_5c69d90127290c53))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStrings__uset_UPDATESURFACE(this, jr_str(jls_2e14f48bd3397ef4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStrings__uset_ON_SET_DISPLAYABLE(this, jr_str(jls_63540754583b8472))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStrings__uset_UNPAUSE(this, jr_str(jls_aeba27c1a82e8a9e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStrings__uset_TOGGLE_MENU(this, jr_str(jls_1c7335adcb8d6dfa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStrings__uset_SET_GAME_OVER(this, jr_str(jls_7d0a8fddcacef2a8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStrings__uset_GAME_STATE(this, jr_str(jls_843b97724063d848))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStrings__uset_SET_GAME_STATE(this, jr_str(jls_eb7d35d30ef73b54))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStrings__uset_STOP_GAME_CANVAS_RUNNABLE_INTERFACE(this, jr_str(jls_12f36f1e39098a40))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameStrings__initFields(this)
    Return 0
End Function
Function GameStrings__new_0%()
    Local this%
    GameStrings__clinit()
    this = jnew(jcid_GameStrings, jsize_GameStrings)
    GameStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameStrings__s_getInstance_0%()
    GameStrings__clinit()
    Return GameStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_12f36f1e39098a40 "stopGameCanvasRunnableInterface"
; jstr jls_1c7335adcb8d6dfa "toggleMenu"
; jstr jls_2e14f48bd3397ef4 "updateSurface"
; jstr jls_5c69d90127290c53 "onGameInitialized"
; jstr jls_63540754583b8472 "onSetDisplayable"
; jstr jls_7d0a8fddcacef2a8 "setGameOver"
; jstr jls_843b97724063d848 "Game State: "
; jstr jls_8bc7c5d6680eb3a0 "processTick"
; jstr jls_aeba27c1a82e8a9e "unPause"
; jstr jls_eb7d35d30ef73b54 "setGameState"

