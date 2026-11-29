; jpackage org.allbinary.android.input.motion
; jclass AnalogControllerHelper extends Object
; jfield AnalogControllerHelper reduceTimeFactor SCALE_VALUE rightTimeElapsedHelper leftTimeElapsedHelper downTimeElapsedHelper upTimeElapsedHelper
Global AnalogControllerHelper__sinit% = 0
Function AnalogControllerHelper__clinit%()
    If (AnalogControllerHelper__sinit <> 0) Then
        Return 0
    EndIf
    AnalogControllerHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AnalogControllerHelper__initFields%(this%)
    AnalogControllerHelper__uset_SCALE_VALUE(this, jgetf_SCALE_VALUE(AnalogControllerConfigurationFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnalogControllerHelper__uset_rightTimeElapsedHelper(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnalogControllerHelper__uset_leftTimeElapsedHelper(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnalogControllerHelper__uset_downTimeElapsedHelper(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnalogControllerHelper__uset_upTimeElapsedHelper(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnalogControllerHelper__init_1%(this%, p_reduceTimeFactor%)
    Local l_reduceTimeFactor%
    l_reduceTimeFactor = p_reduceTimeFactor
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnalogControllerHelper__initFields(this)
    AnalogControllerHelper__uset_reduceTimeFactor(this, l_reduceTimeFactor)
    Return 0
    Return 0
End Function
Function AnalogControllerHelper__new_1%(p_reduceTimeFactor%)
    Local this%
    AnalogControllerHelper__clinit()
    this = jnew(jcid_AnalogControllerHelper, jsize_AnalogControllerHelper)
    AnalogControllerHelper__init_1(this, p_reduceTimeFactor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnalogControllerHelper__m_right_2__pOI%(this%, p_collidableDestroyableDamageableLayer%, p_xAnalogValue%)
    Local l_collidableDestroyableDamageableLayer%, l_xAnalogValue%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    l_xAnalogValue = p_xAnalogValue
    jsetf_delay(AnalogControllerHelper__uget_rightTimeElapsedHelper(this), (jishr(((AnalogControllerHelper__uget_SCALE_VALUE(this) - l_xAnalogValue)), AnalogControllerHelper__uget_reduceTimeFactor(this))))
    If (jm_isTimeTNT_0(AnalogControllerHelper__uget_rightTimeElapsedHelper(this)) <> 0) Then
        jm_right_0(l_collidableDestroyableDamageableLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AnalogControllerHelper__m_left_2__pOI%(this%, p_collidableDestroyableDamageableLayer%, p_xAnalogValue%)
    Local l_collidableDestroyableDamageableLayer%, l_xAnalogValue%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    l_xAnalogValue = p_xAnalogValue
    jsetf_delay(AnalogControllerHelper__uget_leftTimeElapsedHelper(this), (jishr(((AnalogControllerHelper__uget_SCALE_VALUE(this) + l_xAnalogValue)), AnalogControllerHelper__uget_reduceTimeFactor(this))))
    If (jm_isTimeTNT_0(AnalogControllerHelper__uget_leftTimeElapsedHelper(this)) <> 0) Then
        jm_left_0(l_collidableDestroyableDamageableLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AnalogControllerHelper__m_up_2__pOI%(this%, p_collidableDestroyableDamageableLayer%, p_xAnalogValue%)
    Local l_collidableDestroyableDamageableLayer%, l_xAnalogValue%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    l_xAnalogValue = p_xAnalogValue
    jsetf_delay(AnalogControllerHelper__uget_upTimeElapsedHelper(this), (jishr(((AnalogControllerHelper__uget_SCALE_VALUE(this) - l_xAnalogValue)), AnalogControllerHelper__uget_reduceTimeFactor(this))))
    If (jm_isTimeTNT_0(AnalogControllerHelper__uget_upTimeElapsedHelper(this)) <> 0) Then
        jm_up_0(l_collidableDestroyableDamageableLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AnalogControllerHelper__m_down_2__pOI%(this%, p_collidableDestroyableDamageableLayer%, p_xAnalogValue%)
    Local l_collidableDestroyableDamageableLayer%, l_xAnalogValue%
    l_collidableDestroyableDamageableLayer = p_collidableDestroyableDamageableLayer
    l_xAnalogValue = p_xAnalogValue
    jsetf_delay(AnalogControllerHelper__uget_downTimeElapsedHelper(this), (jishr(((AnalogControllerHelper__uget_SCALE_VALUE(this) + l_xAnalogValue)), AnalogControllerHelper__uget_reduceTimeFactor(this))))
    If (jm_isTimeTNT_0(AnalogControllerHelper__uget_downTimeElapsedHelper(this)) <> 0) Then
        jm_down_0(l_collidableDestroyableDamageableLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

