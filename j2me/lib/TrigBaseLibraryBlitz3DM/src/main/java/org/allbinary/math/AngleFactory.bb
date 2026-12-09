; jpackage org.allbinary.math
; jclass AngleFactory extends Object
; jfield AngleFactory logUtil TOTAL_ANGLE QUARTER_TOTAL_ANGLE angleArray NEGATIVE_ONE NOT_ANGLE DOWN UP LEFT RIGHT frameUtil
Global AngleFactory__sinit% = 0
Global AngleFactory__sv_instance% = 0
Function AngleFactory__sget_instance%()
    AngleFactory__clinit()
    Return AngleFactory__sv_instance
    Return 0
End Function
Function AngleFactory__sset_instance%(v%)
    AngleFactory__clinit()
    AngleFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AngleFactory__clinit%()
    If (AngleFactory__sinit <> 0) Then
        Return 0
    EndIf
    AngleFactory__sinit = 1
    Object__clinit()
    AngleFactory__sv_instance = AngleFactory__new_0()
    Return 0
    Return 0
End Function
Function AngleFactory__initFields%(this%)
    AngleFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleFactory__uset_TOTAL_ANGLE(this, 360)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleFactory__uset_QUARTER_TOTAL_ANGLE(this, 90)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleFactory__uset_angleArray(this, jr_newArray(AngleFactory__uget_TOTAL_ANGLE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleFactory__uset_NEGATIVE_ONE(this, jr_i16(($FFFFFFFF)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleFactory__uset_NOT_ANGLE(this, NamedAngle__new_2(AngleFactory__uget_NEGATIVE_ONE(this), jgetf_EMPTY(CommonStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleFactory__uset_frameUtil(this, FrameUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AngleFactory__s_getInstance_0%()
    AngleFactory__clinit()
    Return AngleFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AngleFactory__init_0%(this%)
    Local l_commonPhoneStrings%, l_total%, l_index%, jfirst_N68543%, jfirst_N68778%, jfirst_N69013%
    Local jfirst_N69248%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleFactory__initFields(this)
    l_commonPhoneStrings = CommonPhoneStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_total = jr_i16(jr_alen(AngleFactory__uget_angleArray(this)))
    AngleFactory__uset_UP(this, NamedAngle__new_2(jr_i16(0), jgetf_UP(l_commonPhoneStrings)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AngleFactory__uget_angleArray(this), 0, AngleFactory__uget_UP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 1
    jfirst_N68543 = 1
    Repeat
        If (Not jfirst_N68543) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68543 = 0
        If (Not (l_index < 90)) Then
            Exit
        EndIf
        jr_aset(AngleFactory__uget_angleArray(this), l_index, Angle__new_1(jr_i16(l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleFactory__uset_RIGHT(this, NamedAngle__new_2(jr_i16(90), jgetf_RIGHT(l_commonPhoneStrings)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AngleFactory__uget_angleArray(this), 90, AngleFactory__uget_RIGHT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 91
    jfirst_N68778 = 1
    Repeat
        If (Not jfirst_N68778) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68778 = 0
        If (Not (l_index < 180)) Then
            Exit
        EndIf
        jr_aset(AngleFactory__uget_angleArray(this), l_index, Angle__new_1(jr_i16(l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleFactory__uset_DOWN(this, NamedAngle__new_2(jr_i16(180), jgetf_DOWN(l_commonPhoneStrings)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AngleFactory__uget_angleArray(this), 180, AngleFactory__uget_DOWN(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 181
    jfirst_N69013 = 1
    Repeat
        If (Not jfirst_N69013) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69013 = 0
        If (Not (l_index < 270)) Then
            Exit
        EndIf
        jr_aset(AngleFactory__uget_angleArray(this), l_index, Angle__new_1(jr_i16(l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleFactory__uset_LEFT(this, NamedAngle__new_2(jr_i16(270), jgetf_LEFT(l_commonPhoneStrings)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AngleFactory__uget_angleArray(this), 270, AngleFactory__uget_LEFT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 271
    jfirst_N69248 = 1
    Repeat
        If (Not jfirst_N69248) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69248 = 0
        If (Not (l_index < l_total)) Then
            Exit
        EndIf
        jr_aset(AngleFactory__uget_angleArray(this), l_index, Angle__new_1(jr_i16(l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AngleFactory__new_0%()
    Local this%
    AngleFactory__clinit()
    this = jnew(jcid_AngleFactory, jsize_AngleFactory)
    AngleFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AngleFactory__m_getAt_1__pI%(this%, p_index%)
    Local l_index%, l_adjustedIndex%
    l_index = p_index
    l_adjustedIndex = jm_adjustAngleToFrameAngle_1__hI(AngleFactory__uget_frameUtil(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jr_aget(AngleFactory__uget_angleArray(this), l_adjustedIndex)
    Return 0
    Return 0
End Function
Function AngleFactory__m_getClosestDirection_1__pI%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    If ((((l_angle >= 315) And (l_angle < 360))) Or (((l_angle >= 0) And (l_angle < 45)))) Then
        Return AngleFactory__uget_UP(this)
    ElseIf ((l_angle >= 45) And (l_angle < 135)) Then
        Return AngleFactory__uget_RIGHT(this)
    ElseIf ((l_angle >= 135) And (l_angle < 225)) Then
        Return AngleFactory__uget_DOWN(this)
    ElseIf ((l_angle >= 225) And (l_angle < 315)) Then
        Return AngleFactory__uget_LEFT(this)
    EndIf
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AngleFactory__m_getGeneralDirection_0%(this%)
    Return AngleFactory__uget_NOT_ANGLE(this)
    Return 0
    Return 0
End Function
Function AngleFactory__s_main_1__pA%(p_args%)
    Local l_args%, l_stringMaker%, l_angleFactory%, l_index%, jfirst_N70164%
    AngleFactory__clinit()
    l_args = p_args
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_angleFactory = AngleFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70164 = 1
    Repeat
        If (Not jfirst_N70164) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70164 = 0
        If (Not (l_index < 360)) Then
            Exit
        EndIf
        jm_append_1__hS(jm_appendshort_1__hI(jm_append_1__hS(jm_appendint_1__hI(l_stringMaker, l_index), jgetf_FORWARD_SLASH(CommonSeps__s_getInstance_0())), jm_getValue_0(jm_getClosestDirection_1__hI(l_angleFactory, l_index))), jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSSS(LogUtil__s_getInstance_0(), jm_toString_0(l_stringMaker), jr_str(jls_fad58de7366495db), jr_str(jls_fad58de7366495db))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_fad58de7366495db "main"

