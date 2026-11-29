; jpackage org.allbinary.graphics.threed
; jclass RatioProcessor extends Object
Global RatioProcessor__sinit% = 0
Function RatioProcessor__clinit%()
    If (RatioProcessor__sinit <> 0) Then
        Return 0
    EndIf
    RatioProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RatioProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function RatioProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RatioProcessor__initFields(this)
    Return 0
End Function
Function RatioProcessor__new_0%()
    Local this%
    RatioProcessor__clinit()
    this = jnew(jcid_RatioProcessor, jsize_RatioProcessor)
    RatioProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RatioProcessor__m_setCustom_3__pIID%(this%, p_width%, p_height%, p_ratio%)
    Local l_width%, l_height%, l_ratio%
    l_width = p_width
    l_height = p_height
    l_ratio = p_ratio
    Return 0
    Return 0
End Function

