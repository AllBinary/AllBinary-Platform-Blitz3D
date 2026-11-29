; jpackage org.allbinary.graphics.color
; jclass BasicColorFactory extends Object
; jfield BasicColorFactory NULL_COLOR TAN SKIN_PINK RED LIGHT_RED DARK_GREEN GREEN LIGHT_GREEN PURPLE BLUE LIGHT_BLUE VERY_LIGHT_BLUE PUCE AQUA YELLOW PINK BLACK GREY LIGHT_GREY DARK_GREY ORANGE BROWN WHITE TRANSPARENT_COLOR TRANSPARENT_GREY TRANSPARENT_BLACK TRANSPARENT_RED CLEAR_COLOR BORDER_COLOR
Global BasicColorFactory__sinit% = 0
Global BasicColorFactory__sv_instance% = 0
Function BasicColorFactory__sget_instance%()
    BasicColorFactory__clinit()
    Return BasicColorFactory__sv_instance
    Return 0
End Function
Function BasicColorFactory__sset_instance%(v%)
    BasicColorFactory__clinit()
    BasicColorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BasicColorFactory__clinit%()
    If (BasicColorFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__sinit = 1
    Object__clinit()
    BasicColorFactory__sv_instance = BasicColorFactory__new_0()
    Return 0
    Return 0
End Function
Function BasicColorFactory__initFields%(this%)
    BasicColorFactory__uset_NULL_COLOR(this, jm_createInstanceARGB_5__hIIIIS(this, 255, 255, 255, 255, jr_str(jls_679f4d792623b9b3)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_TAN(this, jm_createInstance_1__hI(this, 15325365))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_SKIN_PINK(this, jm_createInstance_1__hI(this, 16633550))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_RED(this, jm_createInstanceAN_3__hIIS(this, jgetf_ALPHA(BasicColorUtil__s_getInstance_0()), 16711680, jr_str(jls_bda9643ac6601722)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_LIGHT_RED(this, jm_createInstanceAN_3__hIIS(this, jgetf_ALPHA(BasicColorUtil__s_getInstance_0()), 16752800, jr_str(jls_0dd03dcec8454d4e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_DARK_GREEN(this, jm_createInstance_1__hI(this, 65280))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_GREEN(this, jm_createInstanceAN_3__hIIS(this, jgetf_ALPHA(BasicColorUtil__s_getInstance_0()), 56576, jr_str(jls_9f27410725ab8cc8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_LIGHT_GREEN(this, jm_createInstance_1__hI(this, 30464))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_PURPLE(this, jm_createInstanceAN_3__hIIS(this, jgetf_ALPHA(BasicColorUtil__s_getInstance_0()), 4194368, jr_str(jls_bb7aedfa61007447)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_BLUE(this, jm_createInstanceAN_3__hIIS(this, jgetf_ALPHA(BasicColorUtil__s_getInstance_0()), 255, jr_str(jls_48d6215903dff562)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_LIGHT_BLUE(this, jm_createInstance_1__hI(this, 43775))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_VERY_LIGHT_BLUE(this, jm_createInstance_1__hI(this, 51))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_PUCE(this, jm_createInstance_1__hI(this, 16711850))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_AQUA(this, jm_createInstance_1__hI(this, 65535))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_YELLOW(this, jm_createInstanceAN_3__hIIS(this, jgetf_ALPHA(BasicColorUtil__s_getInstance_0()), 16776960, jr_str(jls_d487dd0b55dfcacd)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_PINK(this, jm_createInstance_1__hI(this, 16711935))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_BLACK(this, jm_createInstanceAN_3__hIIS(this, jgetf_ALPHA(BasicColorUtil__s_getInstance_0()), 0, jr_str(jls_1ffd9e753c8054cc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_GREY(this, jm_createInstanceAN_3__hIIS(this, jgetf_ALPHA(BasicColorUtil__s_getInstance_0()), 11184810, jr_str(jls_ca50000a180a293d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_LIGHT_GREY(this, jm_createInstance_1__hI(this, 12632256))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_DARK_GREY(this, jm_createInstance_1__hI(this, 4210752))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_ORANGE(this, jm_createInstance_1__hI(this, 14710552))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_BROWN(this, jm_createInstance_1__hI(this, 9792256))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_WHITE(this, jm_createInstance_1__hI(this, 16777215))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_TRANSPARENT_COLOR(this, jm_createInstanceAN_3__hIIS(this, 0, 0, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_TRANSPARENT_GREY(this, jm_createInstanceAN_3__hIIS(this, 1375731712, 15527148, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_TRANSPARENT_BLACK(this, jm_createInstanceAN_3__hIIS(this, 1375731712, 0, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_TRANSPARENT_RED(this, jm_createInstanceAN_3__hIIS(this, 1375731712, 16711680, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_CLEAR_COLOR(this, BasicColorFactory__uget_BLACK(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorFactory__uset_BORDER_COLOR(this, BasicColorFactory__uget_WHITE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicColorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicColorFactory__initFields(this)
    Return 0
End Function
Function BasicColorFactory__new_0%()
    Local this%
    BasicColorFactory__clinit()
    this = jnew(jcid_BasicColorFactory, jsize_BasicColorFactory)
    BasicColorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicColorFactory__s_getInstance_0%()
    BasicColorFactory__clinit()
    Return BasicColorFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BasicColorFactory__m_createInstance_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return BasicColor__new_3(jgetf_ALPHA(BasicColorUtil__s_getInstance_0()), l_value, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function BasicColorFactory__m_createInstanceA_2__pII%(this%, p_alphaValue%, p_value%)
    Local l_alphaValue%, l_value%
    l_alphaValue = p_alphaValue
    l_value = p_value
    Return BasicColor__new_3(l_alphaValue, l_value, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function BasicColorFactory__m_createInstanceAN_3__pIIS%(this%, p_alphaValue%, p_value%, p_name%)
    Local l_alphaValue%, l_value%, l_name%
    l_alphaValue = p_alphaValue
    l_value = p_value
    l_name = p_name
    Return BasicColor__new_3(l_alphaValue, l_value, l_name)
    Return 0
    Return 0
End Function
Function BasicColorFactory__m_createInstanceARGB_5__pIIIIS%(this%, p_alphaValue%, p_r%, p_g%, p_b%, p_name%)
    Local l_alphaValue%, l_r%, l_g%, l_b%, l_name%, l_ALPHA_MASK%
    l_alphaValue = p_alphaValue
    l_r = p_r
    l_g = p_g
    l_b = p_b
    l_name = p_name
    l_ALPHA_MASK = $FF000000
    Return BasicColor__new_3(l_alphaValue, (((((((jishl(l_alphaValue, 24)) And l_ALPHA_MASK))) + ((((jishl(l_r, 16)) And 16711680)))) + ((((jishl(l_g, 8)) And 65280)))) + (((l_b And 255)))), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
; jstr jls_0dd03dcec8454d4e "light red"
; jstr jls_1ffd9e753c8054cc "black"
; jstr jls_48d6215903dff562 "blue"
; jstr jls_679f4d792623b9b3 "null color"
; jstr jls_9f27410725ab8cc8 "green"
; jstr jls_bb7aedfa61007447 "purple"
; jstr jls_bda9643ac6601722 "red"
; jstr jls_ca50000a180a293d "grey"
; jstr jls_d487dd0b55dfcacd "yellow"

