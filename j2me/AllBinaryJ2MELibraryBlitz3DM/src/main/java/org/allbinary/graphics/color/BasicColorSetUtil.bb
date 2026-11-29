; jpackage org.allbinary.graphics.color
; jclass BasicColorSetUtil extends Object
Global BasicColorSetUtil__sinit% = 0
Global BasicColorSetUtil__sv_instance% = 0
Function BasicColorSetUtil__sget_instance%()
    BasicColorSetUtil__clinit()
    Return BasicColorSetUtil__sv_instance
    Return 0
End Function
Function BasicColorSetUtil__sset_instance%(v%)
    BasicColorSetUtil__clinit()
    BasicColorSetUtil__sv_instance = v
    Return v
    Return 0
End Function
Function BasicColorSetUtil__clinit%()
    If (BasicColorSetUtil__sinit <> 0) Then
        Return 0
    EndIf
    BasicColorSetUtil__sinit = 1
    Object__clinit()
    BasicColorSetUtil__sv_instance = BasicColorSetUtil__new_0()
    Return 0
    Return 0
End Function
Function BasicColorSetUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicColorSetUtil__s_getInstance_0%()
    BasicColorSetUtil__clinit()
    Return BasicColorSetUtil__sget_instance()
    Return 0
    Return 0
End Function
Function BasicColorSetUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicColorSetUtil__initFields(this)
    Return 0
    Return 0
End Function
Function BasicColorSetUtil__new_0%()
    Local this%
    BasicColorSetUtil__clinit()
    this = jnew(jcid_BasicColorSetUtil, jsize_BasicColorSetUtil)
    BasicColorSetUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicColorSetUtil__m_setBasicColorP_2__pOO%(this%, p_graphics%, p_basicColor%)
    Local l_graphics%, l_basicColor%
    l_graphics = p_graphics
    l_basicColor = p_basicColor
    jm_setColor_1__hI(l_graphics, jm_intValue_0(l_basicColor))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicColorSetUtil__m_setBasicColorP3_3__pOOI%(this%, p_graphics%, p_basicColor%, p_value%)
    Local l_graphics%, l_basicColor%, l_value%
    l_graphics = p_graphics
    l_basicColor = p_basicColor
    l_value = p_value
    jm_setColor_1__hI(l_graphics, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

