; jpackage org.allbinary.media.image.comparison
; jclass ChangedPixelsUtil extends Object
Global ChangedPixelsUtil__sinit% = 0
Global ChangedPixelsUtil__sv_START_X% = 0
Function ChangedPixelsUtil__sget_START_X%()
    ChangedPixelsUtil__clinit()
    Return ChangedPixelsUtil__sv_START_X
    Return 0
End Function
Function ChangedPixelsUtil__sset_START_X%(v%)
    ChangedPixelsUtil__clinit()
    ChangedPixelsUtil__sv_START_X = v
    Return v
    Return 0
End Function
Global ChangedPixelsUtil__sv_START_Y% = 0
Function ChangedPixelsUtil__sget_START_Y%()
    ChangedPixelsUtil__clinit()
    Return ChangedPixelsUtil__sv_START_Y
    Return 0
End Function
Function ChangedPixelsUtil__sset_START_Y%(v%)
    ChangedPixelsUtil__clinit()
    ChangedPixelsUtil__sv_START_Y = v
    Return v
    Return 0
End Function
Global ChangedPixelsUtil__sv_OFFSET% = 0
Function ChangedPixelsUtil__sget_OFFSET%()
    ChangedPixelsUtil__clinit()
    Return ChangedPixelsUtil__sv_OFFSET
    Return 0
End Function
Function ChangedPixelsUtil__sset_OFFSET%(v%)
    ChangedPixelsUtil__clinit()
    ChangedPixelsUtil__sv_OFFSET = v
    Return v
    Return 0
End Function
Global ChangedPixelsUtil__sv_SCAN_SIZE% = 0
Function ChangedPixelsUtil__sget_SCAN_SIZE%()
    ChangedPixelsUtil__clinit()
    Return ChangedPixelsUtil__sv_SCAN_SIZE
    Return 0
End Function
Function ChangedPixelsUtil__sset_SCAN_SIZE%(v%)
    ChangedPixelsUtil__clinit()
    ChangedPixelsUtil__sv_SCAN_SIZE = v
    Return v
    Return 0
End Function
Global ChangedPixelsUtil__sv_CLEAR_INT_ARRAY% = 0
Function ChangedPixelsUtil__sget_CLEAR_INT_ARRAY%()
    ChangedPixelsUtil__clinit()
    Return ChangedPixelsUtil__sv_CLEAR_INT_ARRAY
    Return 0
End Function
Function ChangedPixelsUtil__sset_CLEAR_INT_ARRAY%(v%)
    ChangedPixelsUtil__clinit()
    ChangedPixelsUtil__sv_CLEAR_INT_ARRAY = v
    Return v
    Return 0
End Function
Function ChangedPixelsUtil__clinit%()
    If (ChangedPixelsUtil__sinit <> 0) Then
        Return 0
    EndIf
    ChangedPixelsUtil__sinit = 1
    Object__clinit()
    ChangedPixelsUtil__sv_START_X = 0
    ChangedPixelsUtil__sv_START_Y = 0
    ChangedPixelsUtil__sv_OFFSET = 0
    ChangedPixelsUtil__sv_SCAN_SIZE = 0
    ChangedPixelsUtil__sv_CLEAR_INT_ARRAY = jr_newArray((1800 * 1600))
    Return 0
    Return 0
End Function
Function ChangedPixelsUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ChangedPixelsUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ChangedPixelsUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ChangedPixelsUtil__new_0%()
    Local this%
    ChangedPixelsUtil__clinit()
    this = jnew(jcid_ChangedPixelsUtil, jsize_ChangedPixelsUtil)
    ChangedPixelsUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ChangedPixelsUtil__s_generateBufferedImageChacheables_1__pO%(p_imageComparisonInfo%)
    Local l_imageComparisonInfo%, l_bufferedImageCacheables%, l_originalBufferedImage%, l_bufferedImageInfo%
    Local l_poolInterface%, l_index%, jfirst_N68472%, l_bufferedImageCacheable%, l_vector%, l_size%
    Local jfirst_N68912%, l_pixelDelta%
    ChangedPixelsUtil__clinit()
    l_imageComparisonInfo = p_imageComparisonInfo
    l_bufferedImageCacheables = 0
    l_originalBufferedImage = jr_aget(jm_getBufferedImages_0(l_imageComparisonInfo), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImageCacheables = jr_newArray(2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImageInfo = BufferedImageInfoFactory__s_getInstance_3__hIII(jgetf_imageWidth(l_imageComparisonInfo), jgetf_imageHeight(l_imageComparisonInfo), jm_getType_0(l_originalBufferedImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_poolInterface = BufferedImagePoolSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68472 = 1
    Repeat
        If (Not jfirst_N68472) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68472 = 0
        If (Not (l_index < jr_alen(l_bufferedImageCacheables))) Then
            Exit
        EndIf
        l_bufferedImageCacheable = jm_remove_1__hO(l_poolInterface, l_bufferedImageInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_bufferedImageCacheables, l_index, l_bufferedImageCacheable)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRGB_7__hIIIIAII(jm_getBufferedImage_0(jr_aget(l_bufferedImageCacheables, l_index)), ChangedPixelsUtil__sget_START_X(), ChangedPixelsUtil__sget_START_Y(), jm_getWidth_0(l_bufferedImageInfo), jm_getHeight_0(l_bufferedImageInfo), ChangedPixelsUtil__sget_CLEAR_INT_ARRAY(), ChangedPixelsUtil__sget_OFFSET(), ChangedPixelsUtil__sget_SCAN_SIZE())
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = jm_getNonMatchingPixelVector_0(l_imageComparisonInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68912 = 1
    Repeat
        If (Not jfirst_N68912) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68912 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_pixelDelta = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getColorDelta_0(l_pixelDelta) = 0) Then
            jr_print(jr_str(jls_d803fc5fcf6b3f13))
            If (jexc <> 0) Then
                Exit
            EndIf
            System__s_exit_1__hI(0)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setRGB_3__hIII(jm_getBufferedImage_0(jr_aget(l_bufferedImageCacheables, 0)), jm_getX_0(jm_getPoint_0(l_pixelDelta)), jm_getY_0(jm_getPoint_0(l_pixelDelta)), jm_getRgb1_0(jm_getColorDelta_0(l_pixelDelta)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRGB_3__hIII(jm_getBufferedImage_0(jr_aget(l_bufferedImageCacheables, 1)), jm_getX_0(jm_getPoint_0(l_pixelDelta)), jm_getY_0(jm_getPoint_0(l_pixelDelta)), jm_getRgb2_0(jm_getColorDelta_0(l_pixelDelta)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bufferedImageCacheables
    Return 0
    Return 0
End Function
; jstr jls_d803fc5fcf6b3f13 "ColorDelta"

