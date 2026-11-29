; jpackage org.allbinary.input.automation.module.game
; jclass GraphicsAnalysisUtil extends Object
Global GraphicsAnalysisUtil__sinit% = 0
Global GraphicsAnalysisUtil__sv_MAX% = 0
Function GraphicsAnalysisUtil__sget_MAX%()
    GraphicsAnalysisUtil__clinit()
    Return GraphicsAnalysisUtil__sv_MAX
    Return 0
End Function
Function GraphicsAnalysisUtil__sset_MAX%(v%)
    GraphicsAnalysisUtil__clinit()
    GraphicsAnalysisUtil__sv_MAX = v
    Return v
    Return 0
End Function
Function GraphicsAnalysisUtil__clinit%()
    If (GraphicsAnalysisUtil__sinit <> 0) Then
        Return 0
    EndIf
    GraphicsAnalysisUtil__sinit = 1
    Object__clinit()
    GraphicsAnalysisUtil__sv_MAX = 122
    Return 0
    Return 0
End Function
Function GraphicsAnalysisUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function GraphicsAnalysisUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsAnalysisUtil__initFields(this)
    Return 0
    Return 0
End Function
Function GraphicsAnalysisUtil__new_0%()
    Local this%
    GraphicsAnalysisUtil__clinit()
    this = jnew(jcid_GraphicsAnalysisUtil, jsize_GraphicsAnalysisUtil)
    GraphicsAnalysisUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GraphicsAnalysisUtil__s_getNominator_4__pOOOO%(p_bufferedImage%, p_min_x%, p_max_x%, p_y%)
    Local l_bufferedImage%, l_min_x%, l_max_x%, l_y%, l_index%, jfirst_N67176%, l_colorInteger%
    Local l_automaticCacheInterface%, l_colorCacheable%, l_color%, jt_0%, jt_1%
    GraphicsAnalysisUtil__clinit()
    l_bufferedImage = p_bufferedImage
    l_min_x = p_min_x
    l_max_x = p_max_x
    l_y = p_y
    l_index = jm_intValue_0(l_max_x)
    jfirst_N67176 = 1
    Repeat
        If (Not jfirst_N67176) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67176 = 0
        If (Not (l_index > jm_intValue_0(l_min_x))) Then
            Exit
        EndIf
        l_colorInteger = Integer__s_valueOf_1__hU(jm_getRGB_2__hII(l_bufferedImage, l_index, jm_intValue_0(l_y)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_automaticCacheInterface = ColorCacheFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_colorCacheable = jm_get_1__hO(l_automaticCacheInterface, l_colorInteger)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_color = jm_getColor_0(l_colorCacheable)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (jm_getRed_0(l_color) < GraphicsAnalysisUtil__sget_MAX())
        If jt_0 Then
            jt_0 = (jm_getGreen_0(l_color) < GraphicsAnalysisUtil__sget_MAX())
        EndIf
        jt_1 = jt_0
        If jt_1 Then
            jt_1 = (jm_getBlue_0(l_color) < GraphicsAnalysisUtil__sget_MAX())
        EndIf
        If jt_1 Then
        Else
            Return jl2d((l_index - jm_intValue_0(l_min_x)))
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function

