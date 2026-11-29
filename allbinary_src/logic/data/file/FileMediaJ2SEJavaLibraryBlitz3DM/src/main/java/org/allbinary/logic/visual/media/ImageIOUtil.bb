; jpackage org.allbinary.logic.visual.media
; jclass ImageIOUtil extends Object
Global ImageIOUtil__sinit% = 0
Function ImageIOUtil__clinit%()
    If (ImageIOUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageIOUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageIOUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageIOUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageIOUtil__initFields(this)
    Return 0
End Function
Function ImageIOUtil__new_0%()
    Local this%
    ImageIOUtil__clinit()
    this = jnew(jcid_ImageIOUtil, jsize_ImageIOUtil)
    ImageIOUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageIOUtil__s_read_1__pO%(p_file%)
    Local l_file%
    ImageIOUtil__clinit()
    l_file = p_file
    Return ImageIO__s_read_1__hU(AbFileNativeUtil__s_get_1__hO(l_file))
    Return 0
    Return 0
End Function
Function ImageIOUtil__s_write_3__pOSO%(p_renderedImage%, p_name%, p_file%)
    Local l_renderedImage%, l_name%, l_file%
    ImageIOUtil__clinit()
    l_renderedImage = p_renderedImage
    l_name = p_name
    l_file = p_file
    Return ImageIO__s_write_3__hOSU(l_renderedImage, l_name, AbFileNativeUtil__s_get_1__hO(l_file))
    Return 0
    Return 0
End Function

