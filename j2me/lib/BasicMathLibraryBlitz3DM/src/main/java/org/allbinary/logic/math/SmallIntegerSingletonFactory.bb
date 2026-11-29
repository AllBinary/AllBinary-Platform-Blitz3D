; jpackage org.allbinary.logic.math
; jclass SmallIntegerSingletonFactory extends Object
; jfield SmallIntegerSingletonFactory NEGATIVE_MAX POSITIVE_MAX INTEGER_ARRAY STRING_ARRAY MIN lastMin lastNegativeMin
Global SmallIntegerSingletonFactory__sinit% = 0
Global SmallIntegerSingletonFactory__sv_instance% = 0
Function SmallIntegerSingletonFactory__sget_instance%()
    SmallIntegerSingletonFactory__clinit()
    Return SmallIntegerSingletonFactory__sv_instance
    Return 0
End Function
Function SmallIntegerSingletonFactory__sset_instance%(v%)
    SmallIntegerSingletonFactory__clinit()
    SmallIntegerSingletonFactory__sv_instance = v
    Return v
    Return 0
End Function
Function SmallIntegerSingletonFactory__clinit%()
    If (SmallIntegerSingletonFactory__sinit <> 0) Then
        Return 0
    EndIf
    SmallIntegerSingletonFactory__sinit = 1
    Object__clinit()
    SmallIntegerSingletonFactory__sv_instance = SmallIntegerSingletonFactory__new_0()
    Return 0
    Return 0
End Function
Function SmallIntegerSingletonFactory__initFields%(this%)
    SmallIntegerSingletonFactory__uset_NEGATIVE_MAX(this, 500)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallIntegerSingletonFactory__uset_POSITIVE_MAX(this, 721)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallIntegerSingletonFactory__uset_INTEGER_ARRAY(this, jr_newArray((SmallIntegerSingletonFactory__uget_NEGATIVE_MAX(this) + SmallIntegerSingletonFactory__uget_POSITIVE_MAX(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallIntegerSingletonFactory__uset_STRING_ARRAY(this, jr_newArray((SmallIntegerSingletonFactory__uget_NEGATIVE_MAX(this) + SmallIntegerSingletonFactory__uget_POSITIVE_MAX(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallIntegerSingletonFactory__uset_MIN(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallIntegerSingletonFactory__uset_lastMin(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallIntegerSingletonFactory__uset_lastNegativeMin(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SmallIntegerSingletonFactory__s_getInstance_0%()
    SmallIntegerSingletonFactory__clinit()
    Return SmallIntegerSingletonFactory__sget_instance()
    Return 0
    Return 0
End Function
Function SmallIntegerSingletonFactory__m_getMin_0%(this%)
    Local l_minAllowed%, l_logUtil%
    l_minAllowed = jm_getMinAllowed_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (SmallIntegerSingletonFactory__uget_MIN(this) <= l_minAllowed) Then
        If (J2MEUtil__s_isJ2ME_0() <> 0) Then
        ElseIf (AndroidUtil__s_isAndroid_0() <> 0) Then
            l_logUtil = LogUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(l_logUtil, jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_3b656e1717f70f62)), SmallIntegerSingletonFactory__uget_MIN(this))), this, jr_str(jls_ef4be46bb6f97f97))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_initWithRange_2__hII(this, 657, 6)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_logUtil = LogUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(l_logUtil, jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_0c578753e0e29619)), SmallIntegerSingletonFactory__uget_MIN(this))), this, jr_str(jls_ef4be46bb6f97f97))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_initWithRange_2__hII(this, 720, 6)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (SmallIntegerSingletonFactory__uget_MIN(this) <= l_minAllowed) Then
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSO(l_logUtil, jr_str(jls_a129b03906aa66f7), this, jr_str(jls_ef4be46bb6f97f97), Exception__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return SmallIntegerSingletonFactory__uget_MIN(this)
    Return 0
    Return 0
End Function
Function SmallIntegerSingletonFactory__m_getMinAllowed_0%(this%)
    If (J2MEUtil__s_isJ2ME_0() <> 0) Then
        Return 0
    Else
        If (AndroidUtil__s_isAndroid_0() <> 0) Then
            Return 257
        Else
            Return 23
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function SmallIntegerSingletonFactory__m_initWithRange_2__pII%(this%, p_value%, p_negativeValue%)
    Local l_value%, l_negativeValue%, l_index%, jfirst_N68466%, jfirst_N68627%
    l_value = p_value
    l_negativeValue = p_negativeValue
    l_index = (l_value - 1)
    jfirst_N68466 = 1
    Repeat
        If (Not jfirst_N68466) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N68466 = 0
        If (Not (l_index >= SmallIntegerSingletonFactory__uget_lastMin(this))) Then
            Exit
        EndIf
        jr_aset(SmallIntegerSingletonFactory__uget_INTEGER_ARRAY(this), (l_index + SmallIntegerSingletonFactory__uget_NEGATIVE_MAX(this)), Integer__new_1(l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_negativeValue - 1)
    jfirst_N68627 = 1
    Repeat
        If (Not jfirst_N68627) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N68627 = 0
        If (Not (l_index >= SmallIntegerSingletonFactory__uget_lastNegativeMin(this))) Then
            Exit
        EndIf
        jr_aset(SmallIntegerSingletonFactory__uget_INTEGER_ARRAY(this), l_index, Integer__new_1((0 - l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (SmallIntegerSingletonFactory__uget_lastMin(this) < l_value) Then
        SmallIntegerSingletonFactory__uset_lastMin(this, l_value)
        SmallIntegerSingletonFactory__uset_MIN(this, l_value)
    EndIf
    If (SmallIntegerSingletonFactory__uget_lastNegativeMin(this) < l_negativeValue) Then
        SmallIntegerSingletonFactory__uset_lastNegativeMin(this, l_negativeValue)
    EndIf
    Return 0
    Return 0
End Function
Function SmallIntegerSingletonFactory__m_init_0%(this%)
    Local jt_0%, l_index%, jfirst_N69052%, jfirst_N69216%
    jt_0 = (SmallIntegerSingletonFactory__uget_lastMin(this) < SmallIntegerSingletonFactory__uget_POSITIVE_MAX(this))
    If Not jt_0 Then
        jt_0 = (SmallIntegerSingletonFactory__uget_lastNegativeMin(this) < SmallIntegerSingletonFactory__uget_NEGATIVE_MAX(this))
    EndIf
    If jt_0 Then
        l_index = (SmallIntegerSingletonFactory__uget_POSITIVE_MAX(this) - 1)
        jfirst_N69052 = 1
        Repeat
            If (Not jfirst_N69052) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N69052 = 0
            If (Not (l_index >= SmallIntegerSingletonFactory__uget_lastMin(this))) Then
                Exit
            EndIf
            jr_aset(SmallIntegerSingletonFactory__uget_INTEGER_ARRAY(this), (l_index + SmallIntegerSingletonFactory__uget_NEGATIVE_MAX(this)), Integer__new_1(l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = (SmallIntegerSingletonFactory__uget_NEGATIVE_MAX(this) - 1)
        jfirst_N69216 = 1
        Repeat
            If (Not jfirst_N69216) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N69216 = 0
            If (Not (l_index >= SmallIntegerSingletonFactory__uget_lastNegativeMin(this))) Then
                Exit
            EndIf
            jr_aset(SmallIntegerSingletonFactory__uget_INTEGER_ARRAY(this), l_index, Integer__new_1((0 - l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        SmallIntegerSingletonFactory__uset_lastMin(this, SmallIntegerSingletonFactory__uget_POSITIVE_MAX(this))
        SmallIntegerSingletonFactory__uset_MIN(this, SmallIntegerSingletonFactory__uget_lastMin(this))
        SmallIntegerSingletonFactory__uset_lastNegativeMin(this, SmallIntegerSingletonFactory__uget_NEGATIVE_MAX(this))
    EndIf
    Return 0
    Return 0
End Function
Function SmallIntegerSingletonFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SmallIntegerSingletonFactory__initFields(this)
    jm_initWithRange_2__hII(this, 23, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SmallIntegerSingletonFactory__new_0%()
    Local this%
    SmallIntegerSingletonFactory__clinit()
    this = jnew(jcid_SmallIntegerSingletonFactory, jsize_SmallIntegerSingletonFactory)
    SmallIntegerSingletonFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SmallIntegerSingletonFactory__m_getAt_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jr_aget(SmallIntegerSingletonFactory__uget_INTEGER_ARRAY(this), (l_index + SmallIntegerSingletonFactory__uget_NEGATIVE_MAX(this)))
    Return 0
    Return 0
End Function
Function SmallIntegerSingletonFactory__m_getAtNoThrow_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    If ((l_index + SmallIntegerSingletonFactory__uget_NEGATIVE_MAX(this)) > (jr_alen(SmallIntegerSingletonFactory__uget_INTEGER_ARRAY(this)) - 1)) Then
        Return jr_aget(SmallIntegerSingletonFactory__uget_INTEGER_ARRAY(this), (($FFFFFFFF) + SmallIntegerSingletonFactory__uget_NEGATIVE_MAX(this)))
    EndIf
    Return jr_aget(SmallIntegerSingletonFactory__uget_INTEGER_ARRAY(this), (l_index + SmallIntegerSingletonFactory__uget_NEGATIVE_MAX(this)))
    Return 0
    Return 0
End Function
Function SmallIntegerSingletonFactory__m_createInstance_1__pI%(this%, p_index%)
    Local l_index%, l_integer%
    l_index = p_index
    l_integer = jm_getAt_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_integer = 0) Then
        l_integer = Integer__new_1(l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_integer
    Return 0
    Return 0
End Function
Function SmallIntegerSingletonFactory__m_getString_1__pI%(this%, p_index%)
    Local l_index%, l_i%
    l_index = p_index
    l_i = (l_index + SmallIntegerSingletonFactory__uget_NEGATIVE_MAX(this))
    If (jr_aget(SmallIntegerSingletonFactory__uget_STRING_ARRAY(this), l_i) = 0) Then
        jr_aset(SmallIntegerSingletonFactory__uget_STRING_ARRAY(this), l_i, jm_toString_0(jr_aget(SmallIntegerSingletonFactory__uget_INTEGER_ARRAY(this), l_i)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jr_aget(SmallIntegerSingletonFactory__uget_STRING_ARRAY(this), l_i)
    Return 0
    Return 0
End Function
; jstr jls_0c578753e0e29619 "InputFactory was initialized before GameMidlet or KeyFactoryInitializer - Currently this is occurs on JS build by TouchMotionGestureFactory constructor: "
; jstr jls_3b656e1717f70f62 "Android InputFactory was initialized before GameMidlet: "
; jstr jls_a129b03906aa66f7 "This means you loaded the InputFactory before determining the platform input size requirements."
; jstr jls_ef4be46bb6f97f97 "getMin"

