; jpackage org.allbinary.media.image
; jclass BufferedImageUtil2 extends Object
; jfield BufferedImageUtil2 imageUtil
Global BufferedImageUtil2__sinit% = 0
Global BufferedImageUtil2__sv_instance% = 0
Function BufferedImageUtil2__sget_instance%()
    BufferedImageUtil2__clinit()
    Return BufferedImageUtil2__sv_instance
    Return 0
End Function
Function BufferedImageUtil2__sset_instance%(v%)
    BufferedImageUtil2__clinit()
    BufferedImageUtil2__sv_instance = v
    Return v
    Return 0
End Function
Function BufferedImageUtil2__clinit%()
    If (BufferedImageUtil2__sinit <> 0) Then
        Return 0
    EndIf
    BufferedImageUtil2__sinit = 1
    Object__clinit()
    BufferedImageUtil2__sv_instance = BufferedImageUtil2__new_0()
    Return 0
    Return 0
End Function
Function BufferedImageUtil2__initFields%(this%)
    BufferedImageUtil2__uset_imageUtil(this, ImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BufferedImageUtil2__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BufferedImageUtil2__initFields(this)
    Return 0
End Function
Function BufferedImageUtil2__new_0%()
    Local this%
    BufferedImageUtil2__clinit()
    this = jnew(jcid_BufferedImageUtil2, jsize_BufferedImageUtil2)
    BufferedImageUtil2__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BufferedImageUtil2__s_getInstance_0%()
    BufferedImageUtil2__clinit()
    Return BufferedImageUtil2__sget_instance()
    Return 0
    Return 0
End Function
Function BufferedImageUtil2__m_createSpriteImage_1__pA%(this%, p_bufferedImageArray%)
    Local l_bufferedImageArray%, l_columns%, l_max%, l_rows%, l_bufferedImage%, l_g%, l_columnIndex%
    Local l_rowIndex%, l_index%, jfirst_N68820%, jt_0%
    l_bufferedImageArray = p_bufferedImageArray
    l_columns = jr_alen(l_bufferedImageArray)
    l_max = l_columns
    l_rows = 0
    If (jr_alen(l_bufferedImageArray) < l_columns) Then
        l_columns = jr_alen(l_bufferedImageArray)
    EndIf
    l_rows = (jidiv(jr_alen(l_bufferedImageArray), l_columns))
    If (jirem(jr_alen(l_bufferedImageArray), l_columns) <> 0) Then
        l_rows = (l_rows + 1)
    EndIf
    l_bufferedImage = jm_create_2__hUU(BufferedImageUtil2__uget_imageUtil(this), (jm_getWidth_1__hN(jr_aget(l_bufferedImageArray, 0), 0) * l_columns), (jm_getHeight_1__hN(jr_aget(l_bufferedImageArray, 0), 0) * l_rows))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_g = jm_createGraphics_0(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_columnIndex = 0
    l_rowIndex = 0
    l_index = 0
    jfirst_N68820 = 1
    Repeat
        If (Not jfirst_N68820) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68820 = 0
        If (Not (l_index < jr_alen(l_bufferedImageArray))) Then
            Exit
        EndIf
        jt_0 = (jidiv(l_index, l_max) <> 0)
        If jt_0 Then
            jt_0 = (jirem(l_index, l_max) = 0)
        EndIf
        If jt_0 Then
            l_rowIndex = (l_rowIndex + 1)
            l_columnIndex = 0
        EndIf
        jm_drawImage_6__hOUUUUN(l_g, jr_aget(l_bufferedImageArray, l_index), (jm_getWidth_1__hN(jr_aget(l_bufferedImageArray, l_index), 0) * l_columnIndex), (jm_getHeight_1__hN(jr_aget(l_bufferedImageArray, l_index), 0) * l_rowIndex), jm_getWidth_1__hN(jr_aget(l_bufferedImageArray, l_index), 0), jm_getHeight_1__hN(jr_aget(l_bufferedImageArray, l_index), 0), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_columnIndex = (l_columnIndex + 1)
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_dispose_0(l_g)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bufferedImage
    Return 0
    Return 0
End Function

