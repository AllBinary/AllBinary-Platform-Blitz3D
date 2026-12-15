; jpackage org.allbinary.image
; jclass PaintableToImageUtil extends Object
Global PaintableToImageUtil__sinit% = 0
Global PaintableToImageUtil__sv_instance% = 0
Function PaintableToImageUtil__sget_instance%()
    PaintableToImageUtil__clinit()
    Return PaintableToImageUtil__sv_instance
    Return 0
End Function
Function PaintableToImageUtil__sset_instance%(v%)
    PaintableToImageUtil__clinit()
    PaintableToImageUtil__sv_instance = v
    Return v
    Return 0
End Function
Function PaintableToImageUtil__clinit%()
    If (PaintableToImageUtil__sinit <> 0) Then
        Return 0
    EndIf
    PaintableToImageUtil__sinit = 1
    Object__clinit()
    PaintableToImageUtil__sv_instance = PaintableToImageUtil__new_0()
    Return 0
    Return 0
End Function
Function PaintableToImageUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaintableToImageUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PaintableToImageUtil__initFields(this)
    Return 0
End Function
Function PaintableToImageUtil__new_0%()
    Local this%
    PaintableToImageUtil__clinit()
    this = jnew(jcid_PaintableToImageUtil, jsize_PaintableToImageUtil)
    PaintableToImageUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaintableToImageUtil__s_getImage_3__pOII%(p_paintableInterface%, p_width%, p_height%)
    Local l_paintableInterface%, l_width%, l_height%, l_image%, l_graphics%
    PaintableToImageUtil__clinit()
    l_paintableInterface = p_paintableInterface
    l_width = p_width
    l_height = p_height
    l_image = jm_get_3__hSII(GameFeatureImageCacheFactory__s_getInstance_0(), jm_getName_0(jr_classOfObject(PaintableToImageUtil__sget_instance())), l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphics = jm_getGraphics_0(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(l_paintableInterface, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_image
    Return 0
    Return 0
End Function

