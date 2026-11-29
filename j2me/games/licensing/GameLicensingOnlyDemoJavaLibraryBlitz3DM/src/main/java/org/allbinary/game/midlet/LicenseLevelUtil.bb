; jpackage org.allbinary.game.midlet
; jclass LicenseLevelUtil extends Object
Global LicenseLevelUtil__sinit% = 0
Global LicenseLevelUtil__sv_instance% = 0
Function LicenseLevelUtil__sget_instance%()
    LicenseLevelUtil__clinit()
    Return LicenseLevelUtil__sv_instance
    Return 0
End Function
Function LicenseLevelUtil__sset_instance%(v%)
    LicenseLevelUtil__clinit()
    LicenseLevelUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LicenseLevelUtil__clinit%()
    If (LicenseLevelUtil__sinit <> 0) Then
        Return 0
    EndIf
    LicenseLevelUtil__sinit = 1
    Object__clinit()
    LicenseLevelUtil__sv_instance = LicenseLevelUtil__new_0()
    Return 0
    Return 0
End Function
Function LicenseLevelUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function LicenseLevelUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LicenseLevelUtil__initFields(this)
    Return 0
End Function
Function LicenseLevelUtil__new_0%()
    Local this%
    LicenseLevelUtil__clinit()
    this = jnew(jcid_LicenseLevelUtil, jsize_LicenseLevelUtil)
    LicenseLevelUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseLevelUtil__s_getInstance_0%()
    LicenseLevelUtil__clinit()
    Return LicenseLevelUtil__sget_instance()
    Return 0
    Return 0
End Function
Function LicenseLevelUtil__m_getMaxLevel_2__pII%(this%, p_maxLevel%, p_demoLevel%)
    Local l_maxLevel%, l_demoLevel%
    l_maxLevel = p_maxLevel
    l_demoLevel = p_demoLevel
    Return l_demoLevel
    Return 0
    Return 0
End Function

