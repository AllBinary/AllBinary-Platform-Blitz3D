; jpackage org.allbinary.media.image.comparison.pixel
; jclass PixelDeltaFactory extends Object
; jfield PixelDeltaFactory logUtil
Global PixelDeltaFactory__sinit% = 0
Global PixelDeltaFactory__sv_cacheInterface% = 0
Function PixelDeltaFactory__sget_cacheInterface%()
    PixelDeltaFactory__clinit()
    Return PixelDeltaFactory__sv_cacheInterface
    Return 0
End Function
Function PixelDeltaFactory__sset_cacheInterface%(v%)
    PixelDeltaFactory__clinit()
    PixelDeltaFactory__sv_cacheInterface = v
    Return v
    Return 0
End Function
Function PixelDeltaFactory__clinit%()
    Local l_logUtil%, l_commonStrings%, l_STATIC_BLOCK%, l_instance%, jt_0%, l_e%
    If (PixelDeltaFactory__sinit <> 0) Then
        Return 0
    EndIf
    PixelDeltaFactory__sinit = 1
    Object__clinit()
    PixelDeltaFactory__sv_cacheInterface = 0
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_STATIC_BLOCK = jr_str(jls_8573e08734022cd1)
    l_instance = jr_str(jls_9a078f294884aafd)
    Repeat
        jm_putF_3__hSSS(l_logUtil, jgetf_START(l_commonStrings), l_instance, l_STATIC_BLOCK)
        If (jexc <> 0) Then
            Exit
        EndIf
        PixelDeltaFactory__sset_cacheInterface(CacheInterfaceFactory__s_getInstance_2__hUU(jgetf_CACHE(CacheTypeFactory__s_getInstance_0()), jgetf_THIRTY_MINUTES_TEN_THOUSAND_MAX(CachePolicyFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSSS(l_logUtil, jgetf_END(l_commonStrings), l_instance, l_STATIC_BLOCK)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), l_instance, l_STATIC_BLOCK, l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PixelDeltaFactory__initFields%(this%)
    PixelDeltaFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PixelDeltaFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PixelDeltaFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PixelDeltaFactory__new_0%()
    Local this%
    PixelDeltaFactory__clinit()
    this = jnew(jcid_PixelDeltaFactory, jsize_PixelDeltaFactory)
    PixelDeltaFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PixelDeltaFactory__s_getInstance_4__pIIII%(p_x%, p_y%, p_rgb1%, p_rgb2%)
    Local l_x%, l_y%, l_rgb1%, l_rgb2%, l_point%, l_colorDelta%, l_pixelDelta%
    PixelDeltaFactory__clinit()
    l_x = p_x
    l_y = p_y
    l_rgb1 = p_rgb1
    l_rgb2 = p_rgb2
    l_point = jm_createXY_2__hII(PointFactory__s_getInstance_0(), l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_colorDelta = ColorDeltaFactory__s_getInstance_2__hII(l_rgb1, l_rgb2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pixelDelta = jm_get_1__hU(PixelDeltaFactory__sget_cacheInterface(), PixelDelta__s_getKey_2__hOO(l_point, l_colorDelta))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_pixelDelta = 0) Then
        l_pixelDelta = PixelDelta__new_2(l_point, l_colorDelta)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_pixelDelta
    Return 0
    Return 0
End Function
; jstr jls_8573e08734022cd1 "Static Block"
; jstr jls_9a078f294884aafd "PixelDeltaFactory"

