; jpackage org.allbinary.game.configuration.feature
; jclass InputFeatureFactory extends Object
; jfield InputFeatureFactory REMOVE_DUPLICATE_KEY_PRESSES INPUT_MAPPING MULTI_KEY_PRESS SINGLE_KEY_REPEAT_PRESS SINGLE_KEY_PRESS
Global InputFeatureFactory__sinit% = 0
Global InputFeatureFactory__sv_instance% = 0
Function InputFeatureFactory__sget_instance%()
    InputFeatureFactory__clinit()
    Return InputFeatureFactory__sv_instance
    Return 0
End Function
Function InputFeatureFactory__sset_instance%(v%)
    InputFeatureFactory__clinit()
    InputFeatureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function InputFeatureFactory__clinit%()
    If (InputFeatureFactory__sinit <> 0) Then
        Return 0
    EndIf
    InputFeatureFactory__sinit = 1
    Object__clinit()
    InputFeatureFactory__sv_instance = InputFeatureFactory__new_0()
    Return 0
    Return 0
End Function
Function InputFeatureFactory__initFields%(this%)
    InputFeatureFactory__uset_REMOVE_DUPLICATE_KEY_PRESSES(this, InputFeature__new_1(jr_str(jls_f5f23223d2dd2b38)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFeatureFactory__uset_INPUT_MAPPING(this, InputFeature__new_1(jr_str(jls_0c69274eb9b8d181)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFeatureFactory__uset_MULTI_KEY_PRESS(this, InputFeature__new_1(jr_str(jls_12bb528a0d844687)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFeatureFactory__uset_SINGLE_KEY_REPEAT_PRESS(this, InputFeature__new_1(jr_str(jls_4502012f1f148f7c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFeatureFactory__uset_SINGLE_KEY_PRESS(this, InputFeature__new_1(jr_str(jls_2b90a9b75e08182d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputFeatureFactory__s_getInstance_0%()
    InputFeatureFactory__clinit()
    Return InputFeatureFactory__sget_instance()
    Return 0
    Return 0
End Function
Function InputFeatureFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFeatureFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InputFeatureFactory__new_0%()
    Local this%
    InputFeatureFactory__clinit()
    this = jnew(jcid_InputFeatureFactory, jsize_InputFeatureFactory)
    InputFeatureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputFeatureFactory__m_isSingleKeyProcessing_0%(this%)
    Local l_features%, jt_0%
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isFeature_1__hO(l_features, InputFeatureFactory__uget_SINGLE_KEY_REPEAT_PRESS(this)) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isFeature_1__hO(l_features, InputFeatureFactory__uget_SINGLE_KEY_PRESS(this)) <> 0)
    EndIf
    If jt_0 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0c69274eb9b8d181 "Input Mapping"
; jstr jls_12bb528a0d844687 "Multi Key Press"
; jstr jls_2b90a9b75e08182d "Single Key Press"
; jstr jls_4502012f1f148f7c "Single Key Repeat Press"
; jstr jls_f5f23223d2dd2b38 "Remove Duplicate Key Presses"

