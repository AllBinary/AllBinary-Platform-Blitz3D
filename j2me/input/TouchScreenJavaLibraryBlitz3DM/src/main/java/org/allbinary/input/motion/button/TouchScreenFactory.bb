; jpackage org.allbinary.input.motion.button
; jclass TouchScreenFactory extends Object
; jfield TouchScreenFactory logUtil touch multiTouch multiTouchDistinct touchScreenType
Global TouchScreenFactory__sinit% = 0
Global TouchScreenFactory__sv_SINGLETON% = 0
Function TouchScreenFactory__sget_SINGLETON%()
    TouchScreenFactory__clinit()
    Return TouchScreenFactory__sv_SINGLETON
    Return 0
End Function
Function TouchScreenFactory__sset_SINGLETON%(v%)
    TouchScreenFactory__clinit()
    TouchScreenFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function TouchScreenFactory__clinit%()
    If (TouchScreenFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchScreenFactory__sinit = 1
    Object__clinit()
    TouchScreenFactory__sv_SINGLETON = TouchScreenFactory__new_0()
    Return 0
    Return 0
End Function
Function TouchScreenFactory__initFields%(this%)
    TouchScreenFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchScreenFactory__uset_touchScreenType(this, jgetf_NOTOUCH(TouchScreenTypesFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchScreenFactory__init_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchScreenFactory__initFields(this)
    Repeat
        jm_setTouch_1__hZ(this, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setMultiTouch_1__hZ(this, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(TouchScreenFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), TouchScreenFactory__sget_SINGLETON(), jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchScreenFactory__new_0%()
    Local this%
    TouchScreenFactory__clinit()
    this = jnew(jcid_TouchScreenFactory, jsize_TouchScreenFactory)
    TouchScreenFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchScreenFactory__s_getInstance_0%()
    TouchScreenFactory__clinit()
    Return TouchScreenFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_setMultiTouch_1__pZ%(this%, p_multiTouch%)
    Local l_multiTouch%
    l_multiTouch = p_multiTouch
    TouchScreenFactory__uset_multiTouch(this, l_multiTouch)
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_isMultiTouch_0%(this%)
    Return TouchScreenFactory__uget_multiTouch(this)
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_setTouch_1__pZ%(this%, p_touch%)
    Local l_touch%
    l_touch = p_touch
    TouchScreenFactory__uset_touch(this, l_touch)
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_isTouch_0%(this%)
    Return TouchScreenFactory__uget_touch(this)
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_setMultiTouchDistinct_1__pZ%(this%, p_multiTouchDistinct%)
    Local l_multiTouchDistinct%
    l_multiTouchDistinct = p_multiTouchDistinct
    TouchScreenFactory__uset_multiTouchDistinct(this, l_multiTouchDistinct)
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_isMultiTouchDistinct_0%(this%)
    Return TouchScreenFactory__uget_multiTouchDistinct(this)
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_setTouchScreenType_1__pO%(this%, p_touchScreenType%)
    Local l_touchScreenType%
    l_touchScreenType = p_touchScreenType
    TouchScreenFactory__uset_touchScreenType(this, l_touchScreenType)
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_getTouchScreenType_0%(this%)
    Return TouchScreenFactory__uget_touchScreenType(this)
    Return 0
    Return 0
End Function
Function TouchScreenFactory__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_45a002daa546efd5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isTouch_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_b5febe8e6d0ff241))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isMultiTouch_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_c9905ae1794a75ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isMultiTouchDistinct_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f05e628887a1ff47))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(StringUtil__s_getInstance_0(), jm_getTouchScreenType_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_45a002daa546efd5 "TouchScreen: "
; jstr jls_b5febe8e6d0ff241 " MultiTouch: "
; jstr jls_c9905ae1794a75ba " Distinct MultiTouch: "
; jstr jls_f05e628887a1ff47 " TouchScreenType: "

