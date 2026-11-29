; jpackage org.allbinary.media.image
; jclass AndroidImageUtil extends Object
Global AndroidImageUtil__sinit% = 0
Global AndroidImageUtil__sv_instance% = 0
Function AndroidImageUtil__sget_instance%()
    AndroidImageUtil__clinit()
    Return AndroidImageUtil__sv_instance
    Return 0
End Function
Function AndroidImageUtil__sset_instance%(v%)
    AndroidImageUtil__clinit()
    AndroidImageUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AndroidImageUtil__clinit%()
    If (AndroidImageUtil__sinit <> 0) Then
        Return 0
    EndIf
    AndroidImageUtil__sinit = 1
    Object__clinit()
    AndroidImageUtil__sv_instance = AndroidImageUtil__new_0()
    Return 0
    Return 0
End Function
Function AndroidImageUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function AndroidImageUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AndroidImageUtil__initFields(this)
    Return 0
End Function
Function AndroidImageUtil__new_0%()
    Local this%
    AndroidImageUtil__clinit()
    this = jnew(jcid_AndroidImageUtil, jsize_AndroidImageUtil)
    AndroidImageUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidImageUtil__s_getInstance_0%()
    AndroidImageUtil__clinit()
    Return AndroidImageUtil__sget_instance()
    Return 0
    Return 0
End Function
Function AndroidImageUtil__m_paintBitmap_3__pOOO%(this%, p_bitmap%, p_originalBitmap%, p_paint%)
    Local l_bitmap%, l_originalBitmap%, l_paint%, l_canvas%
    l_bitmap = p_bitmap
    l_originalBitmap = p_originalBitmap
    l_paint = p_paint
    jm_eraseColor_1__hU(l_bitmap, Color__sget_TRANSPARENT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvas = Canvas__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBitmap_1__hO(l_canvas, l_bitmap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawBitmap_4__hODDO(l_canvas, l_originalBitmap, 0, 0, l_paint)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidImageUtil__m_paint_3__pOOO%(this%, p_image%, p_originalImage%, p_paint%)
    Local l_image%, l_originalImage%, l_paint%, l_androidImage%, l_canvas%, l_originalAndroidImage%
    l_image = p_image
    l_originalImage = p_originalImage
    l_paint = p_paint
    l_androidImage = l_image
    jm_eraseColor_1__hU(jm_getBitmap_0(l_androidImage), Color__sget_TRANSPARENT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvas = jm_getCanvas_0(l_androidImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_originalAndroidImage = l_originalImage
    jm_drawBitmap_4__hUDDO(l_canvas, jm_getBitmap_0(l_originalAndroidImage), 0, 0, l_paint)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidImageUtil__m_rotate_4__pOOOO%(this%, p_image%, p_originalImage%, p_matrix%, p_paint%)
    Local l_image%, l_originalImage%, l_matrix%, l_paint%, l_androidImage%, l_canvas%, l_originalAndroidImage%
    l_image = p_image
    l_originalImage = p_originalImage
    l_matrix = p_matrix
    l_paint = p_paint
    l_androidImage = l_image
    jm_eraseColor_1__hU(jm_getBitmap_0(l_androidImage), Color__sget_TRANSPARENT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvas = jm_getCanvas_0(l_androidImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_concat_1__hO(l_canvas, l_matrix)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_originalAndroidImage = l_originalImage
    jm_drawBitmap_4__hUDDO(l_canvas, jm_getBitmap_0(l_originalAndroidImage), 0, 0, l_paint)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

