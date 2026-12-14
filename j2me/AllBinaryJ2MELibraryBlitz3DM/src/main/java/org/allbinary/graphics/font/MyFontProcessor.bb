; jpackage org.allbinary.graphics.font
; jclass MyFontProcessor extends Object
Global MyFontProcessor__sinit% = 0
Global MyFontProcessor__sv_instance% = 0
Function MyFontProcessor__sget_instance%()
    MyFontProcessor__clinit()
    Return MyFontProcessor__sv_instance
    Return 0
End Function
Function MyFontProcessor__sset_instance%(v%)
    MyFontProcessor__clinit()
    MyFontProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function MyFontProcessor__clinit%()
    If (MyFontProcessor__sinit <> 0) Then
        Return 0
    EndIf
    MyFontProcessor__sinit = 1
    Object__clinit()
    MyFontProcessor__sv_instance = MyFontProcessor__new_0()
    Return 0
    Return 0
End Function
Function MyFontProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFontProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MyFontProcessor__initFields(this)
    Return 0
End Function
Function MyFontProcessor__new_0%()
    Local this%
    MyFontProcessor__clinit()
    this = jnew(jcid_MyFontProcessor, jsize_MyFontProcessor)
    MyFontProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFontProcessor__s_defaultCharWidth_1__pO%(p_font%)
    Local l_font%
    MyFontProcessor__clinit()
    l_font = p_font
    Return jm_charWidth_1__hC(l_font, 67)
    Return 0
    Return 0
End Function
Function MyFontProcessor__s_defaultStringWidth_2__pOI%(p_font%, p_size%)
    Local l_font%, l_size%
    MyFontProcessor__clinit()
    l_font = p_font
    l_size = p_size
    Return (MyFontProcessor__s_defaultCharWidth_1__hO__xFont(l_font) * l_size)
    Return 0
    Return 0
End Function
Function MyFontProcessor__s_getInstance_0%()
    MyFontProcessor__clinit()
    Return MyFontProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function MyFontProcessor__m_process_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

