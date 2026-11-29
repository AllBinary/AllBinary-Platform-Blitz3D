; jpackage org.allbinary.business.advertisement
; jclass GameAdStateFactory extends Object implements GameAdStateFactoryInterface
; jfield GameAdStateFactory gameAdStateArray gameAdState
Global GameAdStateFactory__sinit% = 0
Global GameAdStateFactory__sv_instance% = 0
Function GameAdStateFactory__sget_instance%()
    GameAdStateFactory__clinit()
    Return GameAdStateFactory__sv_instance
    Return 0
End Function
Function GameAdStateFactory__sset_instance%(v%)
    GameAdStateFactory__clinit()
    GameAdStateFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameAdStateFactory__clinit%()
    If (GameAdStateFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameAdStateFactory__sinit = 1
    Object__clinit()
    GameAdStateFactory__sv_instance = GameAdStateFactory__new_0()
    Return 0
    Return 0
End Function
Function GameAdStateFactory__initFields%(this%)
    Local jt_0%, jt_1%
    jt_1 = this
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, GameAdState__new_1(AppNameLicensingAdConfiguration__new_0()))
    GameAdStateFactory__uset_gameAdStateArray(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameAdStateFactory__uset_gameAdState(this, jr_aget(GameAdStateFactory__uget_gameAdStateArray(this), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameAdStateFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameAdStateFactory__initFields(this)
    Return 0
End Function
Function GameAdStateFactory__new_0%()
    Local this%
    GameAdStateFactory__clinit()
    this = jnew(jcid_GameAdStateFactory, jsize_GameAdStateFactory)
    GameAdStateFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameAdStateFactory__s_getInstance_0%()
    GameAdStateFactory__clinit()
    Return GameAdStateFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GameAdStateFactory__m_getCurrentInstance_0%(this%)
    Return GameAdStateFactory__uget_gameAdState(this)
    Return 0
    Return 0
End Function
Function GameAdStateFactory__m_getInstanceForApp_1__pO%(this%, p_softwareInformation%)
    Local l_softwareInformation%
    l_softwareInformation = p_softwareInformation
    GameAdStateFactory__uset_gameAdState(this, jr_aget(GameAdStateFactory__uget_gameAdStateArray(this), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jr_aget(GameAdStateFactory__uget_gameAdStateArray(this), 0)
    Return 0
    Return 0
End Function
Function GameAdStateFactory__m_isEnabled_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

