; jpackage org.allbinary.input.media.image
; jclass InputImageType extends Object
; jfield InputImageType name index
Global InputImageType__sinit% = 0
Global InputImageType__sv_hashMap% = 0
Function InputImageType__sget_hashMap%()
    InputImageType__clinit()
    Return InputImageType__sv_hashMap
    Return 0
End Function
Function InputImageType__sset_hashMap%(v%)
    InputImageType__clinit()
    InputImageType__sv_hashMap = v
    Return v
    Return 0
End Function
Global InputImageType__sv_TYPE_VECTOR% = 0
Function InputImageType__sget_TYPE_VECTOR%()
    InputImageType__clinit()
    Return InputImageType__sv_TYPE_VECTOR
    Return 0
End Function
Function InputImageType__sset_TYPE_VECTOR%(v%)
    InputImageType__clinit()
    InputImageType__sv_TYPE_VECTOR = v
    Return v
    Return 0
End Function
Global InputImageType__sv_CAPTURE% = 0
Function InputImageType__sget_CAPTURE%()
    InputImageType__clinit()
    Return InputImageType__sv_CAPTURE
    Return 0
End Function
Function InputImageType__sset_CAPTURE%(v%)
    InputImageType__clinit()
    InputImageType__sv_CAPTURE = v
    Return v
    Return 0
End Function
Global InputImageType__sv_COMPARISON% = 0
Function InputImageType__sget_COMPARISON%()
    InputImageType__clinit()
    Return InputImageType__sv_COMPARISON
    Return 0
End Function
Function InputImageType__sset_COMPARISON%(v%)
    InputImageType__clinit()
    InputImageType__sv_COMPARISON = v
    Return v
    Return 0
End Function
Global InputImageType__sv_MOTION% = 0
Function InputImageType__sget_MOTION%()
    InputImageType__clinit()
    Return InputImageType__sv_MOTION
    Return 0
End Function
Function InputImageType__sset_MOTION%(v%)
    InputImageType__clinit()
    InputImageType__sv_MOTION = v
    Return v
    Return 0
End Function
Function InputImageType__clinit%()
    If (InputImageType__sinit <> 0) Then
        Return 0
    EndIf
    InputImageType__sinit = 1
    Object__clinit()
    InputImageType__sv_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    InputImageType__sv_TYPE_VECTOR = BasicArrayListD__new_0()
    InputImageType__sv_CAPTURE = InputImageType__new_2(jr_str(jls_44a50f07b4bdc577), 0)
    InputImageType__sv_COMPARISON = InputImageType__new_2(jr_str(jls_f6c0e3a1c3cfabd3), 1)
    InputImageType__sv_MOTION = InputImageType__new_2(jr_str(jls_8226588f03da49b8), 2)
    Return 0
    Return 0
End Function
Function InputImageType__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputImageType__init_2%(this%, p_name%, p_index%)
    Local l_name%, l_index%
    l_name = p_name
    l_index = p_index
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputImageType__initFields(this)
    InputImageType__uset_name(this, l_name)
    InputImageType__uset_index(this, l_index)
    jm_add_1__hO(InputImageType__sget_TYPE_VECTOR(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(InputImageType__sget_hashMap(), jm_getName_0(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputImageType__new_2%(p_name%, p_index%)
    Local this%
    InputImageType__clinit()
    this = jnew(jcid_InputImageType, jsize_InputImageType)
    InputImageType__init_2(this, p_name, p_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputImageType__m_toString_0%(this%)
    Return jr_concat(jr_str(jls_dd77541492cc31c9), jm_getName_0(this))
    Return 0
    Return 0
End Function
Function InputImageType__m_getName_0%(this%)
    Return InputImageType__uget_name(this)
    Return 0
    Return 0
End Function
Function InputImageType__s_getInstance_1__pS%(p_imageTypeString%)
    Local l_imageTypeString%
    InputImageType__clinit()
    l_imageTypeString = p_imageTypeString
    Return jm_get_1__hS(InputImageType__sget_hashMap(), l_imageTypeString)
    Return 0
    Return 0
End Function
Function InputImageType__s_getAllAsVector_0%()
    InputImageType__clinit()
    Return InputImageType__sget_TYPE_VECTOR()
    Return 0
    Return 0
End Function
Function InputImageType__m_getIndex_0%(this%)
    Return InputImageType__uget_index(this)
    Return 0
    Return 0
End Function
; jstr jls_44a50f07b4bdc577 "Capture"
; jstr jls_8226588f03da49b8 "Motion"
; jstr jls_dd77541492cc31c9 "ImageType: "
; jstr jls_f6c0e3a1c3cfabd3 "Comparison"

