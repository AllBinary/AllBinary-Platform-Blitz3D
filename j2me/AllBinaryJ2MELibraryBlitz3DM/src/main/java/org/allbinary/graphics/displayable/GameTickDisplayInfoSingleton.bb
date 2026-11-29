; jpackage org.allbinary.graphics.displayable
; jclass GameTickDisplayInfoSingleton extends Object
; jfield GameTickDisplayInfoSingleton displayInfoSingleton lastWidth lastHeight lastHalfWidth lastHalfHeight
Global GameTickDisplayInfoSingleton__sinit% = 0
Global GameTickDisplayInfoSingleton__sv_instance% = 0
Function GameTickDisplayInfoSingleton__sget_instance%()
    GameTickDisplayInfoSingleton__clinit()
    Return GameTickDisplayInfoSingleton__sv_instance
    Return 0
End Function
Function GameTickDisplayInfoSingleton__sset_instance%(v%)
    GameTickDisplayInfoSingleton__clinit()
    GameTickDisplayInfoSingleton__sv_instance = v
    Return v
    Return 0
End Function
Function GameTickDisplayInfoSingleton__clinit%()
    If (GameTickDisplayInfoSingleton__sinit <> 0) Then
        Return 0
    EndIf
    GameTickDisplayInfoSingleton__sinit = 1
    Object__clinit()
    GameTickDisplayInfoSingleton__sv_instance = GameTickDisplayInfoSingleton__new_0()
    Return 0
    Return 0
End Function
Function GameTickDisplayInfoSingleton__initFields%(this%)
    GameTickDisplayInfoSingleton__uset_displayInfoSingleton(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTickDisplayInfoSingleton__uset_lastWidth(this, jm_getLastWidth_0(GameTickDisplayInfoSingleton__uget_displayInfoSingleton(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTickDisplayInfoSingleton__uset_lastHeight(this, jm_getLastHeight_0(GameTickDisplayInfoSingleton__uget_displayInfoSingleton(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTickDisplayInfoSingleton__uset_lastHalfWidth(this, jm_getLastHalfWidth_0(GameTickDisplayInfoSingleton__uget_displayInfoSingleton(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTickDisplayInfoSingleton__uset_lastHalfHeight(this, jm_getLastHalfHeight_0(GameTickDisplayInfoSingleton__uget_displayInfoSingleton(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameTickDisplayInfoSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameTickDisplayInfoSingleton__initFields(this)
    Return 0
End Function
Function GameTickDisplayInfoSingleton__new_0%()
    Local this%
    GameTickDisplayInfoSingleton__clinit()
    this = jnew(jcid_GameTickDisplayInfoSingleton, jsize_GameTickDisplayInfoSingleton)
    GameTickDisplayInfoSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameTickDisplayInfoSingleton__s_getInstance_0%()
    GameTickDisplayInfoSingleton__clinit()
    Return GameTickDisplayInfoSingleton__sget_instance()
    Return 0
    Return 0
End Function
Function GameTickDisplayInfoSingleton__m_update_0%(this%)
    GameTickDisplayInfoSingleton__uset_lastWidth(this, jm_getLastWidth_0(GameTickDisplayInfoSingleton__uget_displayInfoSingleton(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTickDisplayInfoSingleton__uset_lastHeight(this, jm_getLastHeight_0(GameTickDisplayInfoSingleton__uget_displayInfoSingleton(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTickDisplayInfoSingleton__uset_lastHalfWidth(this, jm_getLastHalfWidth_0(GameTickDisplayInfoSingleton__uget_displayInfoSingleton(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTickDisplayInfoSingleton__uset_lastHalfHeight(this, jm_getLastHalfHeight_0(GameTickDisplayInfoSingleton__uget_displayInfoSingleton(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameTickDisplayInfoSingleton__m_getLastWidth_0%(this%)
    Return GameTickDisplayInfoSingleton__uget_lastWidth(this)
    Return 0
    Return 0
End Function
Function GameTickDisplayInfoSingleton__m_getLastHeight_0%(this%)
    Return GameTickDisplayInfoSingleton__uget_lastHeight(this)
    Return 0
    Return 0
End Function
Function GameTickDisplayInfoSingleton__m_getLastHalfWidth_0%(this%)
    Return GameTickDisplayInfoSingleton__uget_lastHalfWidth(this)
    Return 0
    Return 0
End Function
Function GameTickDisplayInfoSingleton__m_getLastHalfHeight_0%(this%)
    Return GameTickDisplayInfoSingleton__uget_lastHalfHeight(this)
    Return 0
    Return 0
End Function

