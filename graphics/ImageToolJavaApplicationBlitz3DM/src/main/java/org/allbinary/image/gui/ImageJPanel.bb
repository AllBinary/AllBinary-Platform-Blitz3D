; jpackage org.allbinary.image.gui
; jclass ImageJPanel extends JPanel
; jfield ImageJPanel logUtil commonStrings canvasStrings isDrawn bufferedImage
Global ImageJPanel__sinit% = 0
Function ImageJPanel__clinit%()
    If (ImageJPanel__sinit <> 0) Then
        Return 0
    EndIf
    ImageJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function ImageJPanel__initFields%(this%)
    ImageJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageJPanel__uset_canvasStrings(this, CanvasStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageJPanel__uset_isDrawn(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageJPanel__init_1%(this%, p_bufferedImage%)
    Local l_bufferedImage%
    l_bufferedImage = p_bufferedImage
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageJPanel__uset_bufferedImage(this, l_bufferedImage)
    jm_setSize_2__hUU(this, jm_getWidth_1__hN(ImageJPanel__uget_bufferedImage(this), 0), jm_getHeight_1__hN(ImageJPanel__uget_bufferedImage(this), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageJPanel__new_1%(p_bufferedImage%)
    Local this%
    ImageJPanel__clinit()
    this = jnew(jcid_ImageJPanel, jsize_ImageJPanel)
    ImageJPanel__init_1(this, p_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageJPanel__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    If (ImageJPanel__uget_isDrawn(this) = 0) Then
        jm_putF_3__hSOS(ImageJPanel__uget_logUtil(this), jgetf_START(ImageJPanel__uget_commonStrings(this)), this, jgetf_PAINT(ImageJPanel__uget_canvasStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drawImage_6__hOIIUUN(l_graphics, ImageJPanel__uget_bufferedImage(this), 0, 0, jm_getWidth_1__hN(ImageJPanel__uget_bufferedImage(this), 0), jm_getHeight_1__hN(ImageJPanel__uget_bufferedImage(this), 0), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        ImageJPanel__uset_isDrawn(this, 1)
    EndIf
    Return 0
    Return 0
End Function
Function ImageJPanel__m_initComponents_0%(this%)
    Local l_layout%
    l_layout = GroupLayout__new_1(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(this, l_layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 400, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 300, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

