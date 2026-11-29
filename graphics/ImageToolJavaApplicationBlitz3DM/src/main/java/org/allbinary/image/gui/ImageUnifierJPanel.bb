; jpackage org.allbinary.image.gui
; jclass ImageUnifierJPanel extends JPanel implements ImageProcessorInputCompositeInterface
; jfield ImageUnifierJPanel logUtil commonStrings imageStrings imagesRatioUtil imageProcessorInput icon imageUnifierProperties result isImageFillIn avgRatioJTextField cellHeightJTextField cellRatioJTextField cellWidthJTextField columnsJTextField downJButton fudgeItJButton imageJList jButton1 jButton2 jButtonOrder jLabel1 jLabel2 jLabel3 jLabel4 jLabel5 jLabel6 jPanel1 jScrollPane1 jScrollPane2 rowsJTextField upJButton
Global ImageUnifierJPanel__sinit% = 0
Function ImageUnifierJPanel__clinit%()
    If (ImageUnifierJPanel__sinit <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__initFields%(this%)
    ImageUnifierJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_imageStrings(this, ImageStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_imagesRatioUtil(this, ImagesRatioUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_isImageFillIn(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__init_1%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setImageProcessorInput_1__hO(this, l_imageProcessorInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__new_1%(p_imageProcessorInput%)
    Local this%
    ImageUnifierJPanel__clinit()
    this = jnew(jcid_ImageUnifierJPanel, jsize_ImageUnifierJPanel)
    ImageUnifierJPanel__init_1(this, p_imageProcessorInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel__m_init_0%(this%)
    Local l_imageProcessorInput%, l_bufferedImageArray%, l_defaultListModel%, l_index%, jfirst_N72706%
    Local l_width%, l_height%, l_newWidth%, l_oldRatio%, l_newHeight%, l_iconBufferedImage%
    Local jt_0%, l_e%
    Repeat
        l_imageProcessorInput = jm_getImageProcessorInput_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedImageArray = jm_getBufferedImageArray_0(l_imageProcessorInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageUnifierJPanel__uset_icon(this, jr_newArray(jr_alen(l_bufferedImageArray)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_defaultListModel = DefaultListModel__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N72706 = 1
        Repeat
            If (Not jfirst_N72706) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N72706 = 0
            If (Not (l_index < jr_alen(l_bufferedImageArray))) Then
                Exit
            EndIf
            l_width = jm_getWidth_0(jr_aget(l_bufferedImageArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_height = jm_getHeight_0(jr_aget(l_bufferedImageArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_newWidth = 52
            l_oldRatio = jd((jf(l_width) / jf(l_height)))
            l_newHeight = jr_d2i((jd((jf(jl2d(l_newWidth)) / jf(l_oldRatio)))))
            l_iconBufferedImage = jm_createBufferedImage_4__hOIIZ(ImageUtil__s_getInstance_0(), jr_aget(l_bufferedImageArray, l_index), l_newWidth, l_newHeight, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(ImageUnifierJPanel__uget_icon(this), l_index, ImageIconUnique__new_2(l_iconBufferedImage, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addElement_1__hO(l_defaultListModel, jr_aget(ImageUnifierJPanel__uget_icon(this), l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setModel_1__hO(ImageUnifierJPanel__uget_imageJList(this), l_defaultListModel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateOnPropertiesChange_0(this)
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
        jm_put_4__hSOSU(ImageUnifierJPanel__uget_logUtil(this), jgetf_EXCEPTION(ImageUnifierJPanel__uget_commonStrings(this)), this, jgetf_INIT(ImageUnifierJPanel__uget_commonStrings(this)), l_e)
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
Function ImageUnifierJPanel__m_updateImage_0%(this%)
    Local l_bufferedImageArray%, l_tempBufferedImageArray%, l_index%, jfirst_N73585%, l_indexedImageIcon%
    Local l_bufferedImage%, l_totalImages%, l_averageRatio%, l_averageRatioString%, jt_0%, l_e%
    Repeat
        l_bufferedImageArray = jm_getBufferedImageArray_0(jm_getImageProcessorInput_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_tempBufferedImageArray = jr_newArray(jr_alen(l_bufferedImageArray))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N73585 = 1
        Repeat
            If (Not jfirst_N73585) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N73585 = 0
            If (Not (l_index < jr_alen(l_bufferedImageArray))) Then
                Exit
            EndIf
            l_indexedImageIcon = jm_getElementAt_1__hI(jm_getModel_0(ImageUnifierJPanel__uget_imageJList(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_bufferedImage = jm_createBufferedImage_4__hOUUZ(ImageUtil__s_getInstance_0(), jr_aget(l_bufferedImageArray, jm_getId_0(l_indexedImageIcon)), jm_getWidth_0(jm_getImageUnifierCell_0(ImageUnifierJPanel__uget_imageUnifierProperties(this))), jm_getHeight_0(jm_getImageUnifierCell_0(ImageUnifierJPanel__uget_imageUnifierProperties(this))), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_tempBufferedImageArray, l_index, l_bufferedImage)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_totalImages = (jm_getRows_0(ImageUnifierJPanel__uget_imageUnifierProperties(this)) * jm_getColumns_0(ImageUnifierJPanel__uget_imageUnifierProperties(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_averageRatio = jm_getAverage_2__hAI(ImageUnifierJPanel__uget_imagesRatioUtil(this), l_tempBufferedImageArray, l_totalImages)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_averageRatioString = jm_toString_0(Double__new_1(l_averageRatio))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_length_0(l_averageRatioString) > 4) Then
            l_averageRatioString = jm_substring_2__hII(l_averageRatioString, 0, 4)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setText_1__hS(ImageUnifierJPanel__uget_avgRatioJTextField(this), l_averageRatioString)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setEnabled_1__hZ(ImageUnifierJPanel__uget_fudgeItJButton(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEqual_2__hAI(ImageUnifierJPanel__uget_imagesRatioUtil(this), l_tempBufferedImageArray, l_totalImages) = 0) Then
            If (ImageUnifierJPanel__uget_isImageFillIn(this) <> 0) Then
                jm_setEnabled_1__hZ(ImageUnifierJPanel__uget_fudgeItJButton(this), 1)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        jm_updateImage_1__hA(this, l_tempBufferedImageArray)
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
        jm_put_4__hSOSU(ImageUnifierJPanel__uget_logUtil(this), jgetf_EXCEPTION(ImageUnifierJPanel__uget_commonStrings(this)), this, jr_str(jls_6f48438339a56415), l_e)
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
Function ImageUnifierJPanel__m_updateImageWithFudgedImages_0%(this%)
    Local l_bufferedImageArray%, l_tempBufferedImageArray%, l_index%, jfirst_N74663%, l_indexedImageIcon%
    Local l_bufferedImage%, l_totalImages%, l_averageRatio%, l_fudgedBufferedImageArray%, jt_0%
    Local l_e%
    Repeat
        l_bufferedImageArray = jm_getBufferedImageArray_0(jm_getImageProcessorInput_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_tempBufferedImageArray = jr_newArray(jr_alen(l_bufferedImageArray))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N74663 = 1
        Repeat
            If (Not jfirst_N74663) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N74663 = 0
            If (Not (l_index < jr_alen(l_bufferedImageArray))) Then
                Exit
            EndIf
            l_indexedImageIcon = jm_getElementAt_1__hI(jm_getModel_0(ImageUnifierJPanel__uget_imageJList(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_bufferedImage = jm_createBufferedImage_4__hOUUZ(ImageUtil__s_getInstance_0(), jr_aget(l_bufferedImageArray, jm_getId_0(l_indexedImageIcon)), jm_getWidth_0(jm_getImageUnifierCell_0(ImageUnifierJPanel__uget_imageUnifierProperties(this))), jm_getHeight_0(jm_getImageUnifierCell_0(ImageUnifierJPanel__uget_imageUnifierProperties(this))), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_tempBufferedImageArray, l_index, l_bufferedImage)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_totalImages = (jm_getRows_0(ImageUnifierJPanel__uget_imageUnifierProperties(this)) * jm_getColumns_0(ImageUnifierJPanel__uget_imageUnifierProperties(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_averageRatio = jm_getAverage_2__hAI(ImageUnifierJPanel__uget_imagesRatioUtil(this), l_tempBufferedImageArray, l_totalImages)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fudgedBufferedImageArray = jm_fudge_3__hAID(ImageUnifierJPanel__uget_imagesRatioUtil(this), l_tempBufferedImageArray, l_totalImages, l_averageRatio)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateImage_1__hA(this, l_fudgedBufferedImageArray)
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
        jm_put_4__hSOSU(ImageUnifierJPanel__uget_logUtil(this), jgetf_EXCEPTION(ImageUnifierJPanel__uget_commonStrings(this)), this, jr_str(jls_3e781360043bb69d), l_e)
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
Function ImageUnifierJPanel__m_updateImage_1__pA%(this%, p_tempBufferedImageArray%)
    Local l_tempBufferedImageArray%, l_image%, l_label%
    l_tempBufferedImageArray = p_tempBufferedImageArray
    ImageUnifierJPanel__uset_result(this, jm_getImage_2__hAO(ImageUnifierUtil__s_getInstance_0(), l_tempBufferedImageArray, ImageUnifierJPanel__uget_imageUnifierProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_image = ImageIcon__new_1(ImageUnifierJPanel__uget_result(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_label = JLabel__new_1(l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(jm_getViewport_0(ImageUnifierJPanel__uget_jScrollPane2(this)), l_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateUI_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_updateOnPropertiesChange_0%(this%)
    Local jt_0%, jt_1%, jt_2%, l_imageUnifierCell%, l_cellRatio%, l_cellRatioString%
    jt_0 = (jm_length_0(jm_getText_0(ImageUnifierJPanel__uget_rowsJTextField(this))) > 0)
    If jt_0 Then
        jt_0 = (jm_length_0(jm_getText_0(ImageUnifierJPanel__uget_columnsJTextField(this))) > 0)
    EndIf
    jt_1 = jt_0
    If jt_1 Then
        jt_1 = (jm_length_0(jm_getText_0(ImageUnifierJPanel__uget_cellWidthJTextField(this))) > 0)
    EndIf
    jt_2 = jt_1
    If jt_2 Then
        jt_2 = (jm_length_0(jm_getText_0(ImageUnifierJPanel__uget_cellHeightJTextField(this))) > 0)
    EndIf
    If jt_2 Then
        ImageUnifierJPanel__uset_imageUnifierProperties(this, ImageUnifierProperties__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setRows_1__hO(ImageUnifierJPanel__uget_imageUnifierProperties(this), Integer__new_1(jm_getText_0(ImageUnifierJPanel__uget_rowsJTextField(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setColumns_1__hO(ImageUnifierJPanel__uget_imageUnifierProperties(this), Integer__new_1(jm_getText_0(ImageUnifierJPanel__uget_columnsJTextField(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_imageUnifierCell = ImageUnifierCell__new_2(Integer__new_1(jm_getText_0(ImageUnifierJPanel__uget_cellWidthJTextField(this))), Integer__new_1(jm_getText_0(ImageUnifierJPanel__uget_cellHeightJTextField(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setImageUnifierCell_1__hO(ImageUnifierJPanel__uget_imageUnifierProperties(this), l_imageUnifierCell)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_cellRatio = (jd((jf(jl2d(jm_getWidth_0(l_imageUnifierCell))) / jf(jm_getHeight_0(l_imageUnifierCell)))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_cellRatioString = jm_toString_0(Double__new_1(l_cellRatio))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_length_0(l_cellRatioString) > 4) Then
            l_cellRatioString = jm_substring_2__hII(l_cellRatioString, 0, 4)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_setText_1__hS(ImageUnifierJPanel__uget_cellRatioJTextField(this), l_cellRatioString)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateImage_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_initComponents_0%(this%)
    Local l_commonPhoneStrings%, l_jPanel1Layout%, l_layout%
    l_commonPhoneStrings = CommonPhoneStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_jScrollPane1(this, JScrollPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_imageJList(this, JList__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_jScrollPane2(this, JScrollPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_jPanel1(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_jButton1(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_upJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_downJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_fudgeItJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_jLabel2(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_columnsJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_rowsJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_jLabel3(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_cellWidthJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_jLabel4(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_cellHeightJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_jLabel5(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_cellRatioJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_jLabel6(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_avgRatioJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_jButton2(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__uset_jButtonOrder(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__u_setMinimumSize_1__hO(this, Dimension__new_2(500, 375))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel__u_setPreferredSize_1__hO(this, Dimension__new_2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(ImageUnifierJPanel__uget_imageJList(this), Dimension__new_2(50, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setViewportView_1__hO(ImageUnifierJPanel__uget_jScrollPane1(this), ImageUnifierJPanel__uget_imageJList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_jButton1(this), jr_str(jls_c9cc8cce247e49ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageUnifierJPanel__uget_jButton1(this), ImageUnifierJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_upJButton(this), jr_str(jls_258f49887ef8d14a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageUnifierJPanel__uget_upJButton(this), ImageUnifierJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_downJButton(this), jr_str(jls_08a38277b0309070))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageUnifierJPanel__uget_downJButton(this), ImageUnifierJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_fudgeItJButton(this), jr_str(jls_97ac414962995c80))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageUnifierJPanel__uget_fudgeItJButton(this), ImageUnifierJPanel_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_jLabel2(this), jr_str(jls_2955eeda289fa0d4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_columnsJTextField(this), jgetf_TWO(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageUnifierJPanel__uget_columnsJTextField(this), ImageUnifierJPanel_5__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addPropertyChangeListener_1__hO(ImageUnifierJPanel__uget_columnsJTextField(this), ImageUnifierJPanel_6__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addKeyListener_1__hO(ImageUnifierJPanel__uget_columnsJTextField(this), ImageUnifierJPanel_7__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_jLabel1(this), jr_str(jls_f29f2298322c60e6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_rowsJTextField(this), jgetf_TWO(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageUnifierJPanel__uget_rowsJTextField(this), ImageUnifierJPanel_8__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_jLabel3(this), jr_str(jls_5619344f63ad9315))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_cellWidthJTextField(this), jr_str(jls_3644a684f98ea8fe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageUnifierJPanel__uget_cellWidthJTextField(this), ImageUnifierJPanel_9__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_jLabel4(this), jr_str(jls_259793af4d947c72))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_cellHeightJTextField(this), jr_str(jls_7ef605fc8dba5425))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageUnifierJPanel__uget_cellHeightJTextField(this), ImageUnifierJPanel_10__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_jLabel5(this), jr_str(jls_2bb0deb3ebebe502))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageUnifierJPanel__uget_cellRatioJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_jLabel6(this), jr_str(jls_00cf8631774f0160))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageUnifierJPanel__uget_avgRatioJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_jButton2(this), jgetf_UPDATE(ImageUnifierJPanel__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageUnifierJPanel__uget_jButton2(this), ImageUnifierJPanel_11__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageUnifierJPanel__uget_jButtonOrder(this), jr_str(jls_a240fa27925a635b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageUnifierJPanel__uget_jButtonOrder(this), ImageUnifierJPanel_12__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel1Layout = GroupLayout__new_1(ImageUnifierJPanel__uget_jPanel1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(ImageUnifierJPanel__uget_jPanel1(this), l_jPanel1Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel1Layout, jm_addGroup_2__hUU(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jgetf_TRAILING(GroupLayout__sget_Alignment()), jm_addContainerGap_0(jm_addGroup_1__hU(jm_addContainerGap_0(jm_createSequentialGroup_0(l_jPanel1Layout)), jm_addComponent_4__hOUII(jm_addGroup_2__hUU(jm_addComponent_5__hOUUII(jm_addComponent_5__hOUUII(jm_addComponent_5__hOUUII(jm_addComponent_5__hOUUII(jm_addComponent_5__hOUUII(jm_addComponent_5__hOUUII(jm_addComponent_5__hOUUII(jm_addGroup_2__hUU(jm_addGroup_2__hUU(jm_addComponent_5__hOUUII(jm_addGroup_1__hU(jm_addComponent_4__hOUII(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_TRAILING(GroupLayout__sget_Alignment())), ImageUnifierJPanel__uget_jButton1(this), GroupLayout__sget_DEFAULT_SIZE(), 151, Short__sget_MAX_VALUE()), jm_addComponent_4__hOUIU(jm_addPreferredGap_3__hUII(jm_addComponent_4__hOUIU(jm_createSequentialGroup_0(l_jPanel1Layout), ImageUnifierJPanel__uget_upJButton(this), GroupLayout__sget_PREFERRED_SIZE(), 71, GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), 10, Short__sget_MAX_VALUE()), ImageUnifierJPanel__uget_downJButton(this), GroupLayout__sget_PREFERRED_SIZE(), 70, GroupLayout__sget_PREFERRED_SIZE())), ImageUnifierJPanel__uget_fudgeItJButton(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 151, Short__sget_MAX_VALUE()), jgetf_LEADING(GroupLayout__sget_Alignment()), jm_addPreferredGap_3__hUIU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_jPanel1Layout), ImageUnifierJPanel__uget_jLabel3(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), 99, GroupLayout__sget_PREFERRED_SIZE())), jgetf_LEADING(GroupLayout__sget_Alignment()), jm_addPreferredGap_3__hUIU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_jPanel1Layout), ImageUnifierJPanel__uget_jLabel4(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), 96, GroupLayout__sget_PREFERRED_SIZE())), ImageUnifierJPanel__uget_avgRatioJTextField(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 151, Short__sget_MAX_VALUE()), ImageUnifierJPanel__uget_jLabel6(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 151, Short__sget_MAX_VALUE()), ImageUnifierJPanel__uget_cellRatioJTextField(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 151, Short__sget_MAX_VALUE()), ImageUnifierJPanel__uget_jLabel5(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 151, Short__sget_MAX_VALUE()), ImageUnifierJPanel__uget_cellHeightJTextField(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 151, Short__sget_MAX_VALUE()), ImageUnifierJPanel__uget_cellWidthJTextField(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 151, Short__sget_MAX_VALUE()), ImageUnifierJPanel__uget_jButton2(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 151, Short__sget_MAX_VALUE()), jgetf_LEADING(GroupLayout__sget_Alignment()), jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_jPanel1Layout), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), ImageUnifierJPanel__uget_jLabel2(this)), ImageUnifierJPanel__uget_jLabel1(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addGroup_1__hU(jm_addComponent_4__hOUII(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), ImageUnifierJPanel__uget_rowsJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 103, Short__sget_MAX_VALUE()), jm_addGap_3__hIII(jm_addComponent_4__hOUII(jm_createSequentialGroup_0(l_jPanel1Layout), ImageUnifierJPanel__uget_columnsJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 102, Short__sget_MAX_VALUE()), 1, 1, 1)))), ImageUnifierJPanel__uget_jButtonOrder(this), GroupLayout__sget_DEFAULT_SIZE(), 151, Short__sget_MAX_VALUE())))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel1Layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addGap_3__hIII(jm_addComponent_4__hOUUU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addGap_3__hIII(jm_addComponent_4__hOUUU(jm_addPreferredGap_3__hUUI(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUUU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUUU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addContainerGap_0(jm_createSequentialGroup_0(l_jPanel1Layout)), ImageUnifierJPanel__uget_jButton1(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ImageUnifierJPanel__uget_upJButton(this)), ImageUnifierJPanel__uget_downJButton(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageUnifierJPanel__uget_jButtonOrder(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageUnifierJPanel__uget_fudgeItJButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ImageUnifierJPanel__uget_jLabel2(this)), ImageUnifierJPanel__uget_columnsJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ImageUnifierJPanel__uget_jLabel1(this)), ImageUnifierJPanel__uget_rowsJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageUnifierJPanel__uget_jLabel3(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageUnifierJPanel__uget_cellWidthJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageUnifierJPanel__uget_jLabel4(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageUnifierJPanel__uget_cellHeightJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageUnifierJPanel__uget_jButton2(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageUnifierJPanel__uget_jLabel5(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE()), ImageUnifierJPanel__uget_cellRatioJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), 7, 7, 7), ImageUnifierJPanel__uget_jLabel6(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageUnifierJPanel__uget_avgRatioJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), 66, 66, 66)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layout = GroupLayout__new_1(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(this, l_layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_4__hOUII(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUUU(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUIU(jm_createSequentialGroup_0(l_layout), ImageUnifierJPanel__uget_jScrollPane1(this), GroupLayout__sget_PREFERRED_SIZE(), 84, GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageUnifierJPanel__uget_jPanel1(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageUnifierJPanel__uget_jScrollPane2(this), GroupLayout__sget_DEFAULT_SIZE(), 527, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_2__hUU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jgetf_TRAILING(GroupLayout__sget_Alignment()), jm_addContainerGap_0(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_layout), jm_addComponent_5__hOUUII(jm_addComponent_5__hOUUII(jm_addComponent_5__hOUIII(jm_createParallelGroup_1__hU(l_layout, jgetf_TRAILING(GroupLayout__sget_Alignment())), ImageUnifierJPanel__uget_jPanel1(this), jgetf_LEADING(GroupLayout__sget_Alignment()), 0, 445, Short__sget_MAX_VALUE()), ImageUnifierJPanel__uget_jScrollPane2(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 445, Short__sget_MAX_VALUE()), ImageUnifierJPanel__uget_jScrollPane1(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 445, Short__sget_MAX_VALUE())))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_jButton2ActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_updateOnPropertiesChange_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_columnsJTextFieldKeyPressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_columnsJTextFieldKeyTyped_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_columnsJTextFieldPropertyChange_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_fudgeItJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_updateImageWithFudgedImages_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_cellHeightJTextFieldActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_updateOnPropertiesChange_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_cellWidthJTextFieldActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_updateOnPropertiesChange_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_columnsJTextFieldActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_updateOnPropertiesChange_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_rowsJTextFieldActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_updateOnPropertiesChange_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_jButton1ActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_fileArray%, l_file%, l_filePath%, l_extensionIndex%, l_outputFile%, jt_0%
    Local l_e%
    l_evt = p_evt
    Repeat
        l_fileArray = jm_getFiles_0(ImageUnifierJPanel__uget_imageProcessorInput(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_file = jr_aget(l_fileArray, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_filePath = jm_getAbsolutePath_0(l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_extensionIndex = jm_indexOf_1__hS(l_filePath, jgetf_PNG_EXTENSION(ImageUnifierJPanel__uget_imageStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_filePath = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hU(jm_append_1__hS(jm_appendint_1__hU(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_substring_2__hII(l_filePath, 0, l_extensionIndex)), jgetf_UNDERSCORE(CommonSeps__s_getInstance_0())), jm_getColumns_0(ImageUnifierJPanel__uget_imageUnifierProperties(this))), jr_str(jls_d28e93a4ef00b2d3)), jm_getRows_0(ImageUnifierJPanel__uget_imageUnifierProperties(this))), jr_str(jls_c774cf77635a9e9f)), jgetf_PNG_EXTENSION(ImageUnifierJPanel__uget_imageStrings(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(ImageUnifierJPanel__uget_logUtil(this), jr_concat(jr_str(jls_35e072fb4db86bc6), l_filePath), this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_outputFile = File__new_1(l_filePath)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_saveWithBatik_2__hUO(ImagePersistanceUtil__s_getInstance_0(), FileWrapperUtil__s_wrapFile_1__hO(l_outputFile), ImageUnifierJPanel__uget_result(this))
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
        jm_put_4__hSOSU(ImageUnifierJPanel__uget_logUtil(this), jgetf_EXCEPTION(ImageUnifierJPanel__uget_commonStrings(this)), this, jr_str(jls_4a4621e9147be57f), l_e)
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
Function ImageUnifierJPanel__m_downJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_index%, l_defaultListModel%, jt_0%, l_indexedImageIcon%
    l_evt = p_evt
    l_index = jm_getSelectedIndex_0(ImageUnifierJPanel__uget_imageJList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_defaultListModel = jm_getModel_0(ImageUnifierJPanel__uget_imageJList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_index >= 0)
    If jt_0 Then
        jt_0 = ((l_index + 1) < jm_size_0(l_defaultListModel))
    EndIf
    If jt_0 Then
        l_indexedImageIcon = jm_removeAt_1(l_defaultListModel, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_insertElementAt_2__hOI(l_defaultListModel, l_indexedImageIcon, (l_index + 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedIndex_1__hI(ImageUnifierJPanel__uget_imageJList(this), (l_index + 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateImage_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_upJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_index%, l_defaultListModel%, l_indexedImageIcon%
    l_evt = p_evt
    l_index = jm_getSelectedIndex_0(ImageUnifierJPanel__uget_imageJList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index > 0) Then
        l_defaultListModel = jm_getModel_0(ImageUnifierJPanel__uget_imageJList(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_indexedImageIcon = jm_removeAt_1(l_defaultListModel, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_insertElementAt_2__hOI(l_defaultListModel, l_indexedImageIcon, (l_index - 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedIndex_1__hI(ImageUnifierJPanel__uget_imageJList(this), (l_index - 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateImage_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_jButtonOrderActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_defaultListModel%, l_size%, l_last%, l_index%, jfirst_N85838%, l_indexedImageIcon%
    l_evt = p_evt
    l_defaultListModel = jm_getModel_0(ImageUnifierJPanel__uget_imageJList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_defaultListModel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_last = (l_size - 1)
    l_index = l_last
    jfirst_N85838 = 1
    Repeat
        If (Not jfirst_N85838) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N85838 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_indexedImageIcon = jm_removeAt_1(l_defaultListModel, l_last)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_insertElementAt_2__hOI(l_defaultListModel, l_indexedImageIcon, (l_last - l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > 0) Then
        jm_setSelectedIndex_1__hI(ImageUnifierJPanel__uget_imageJList(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateImage_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_getImageProcessorInput_0%(this%)
    Return ImageUnifierJPanel__uget_imageProcessorInput(this)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel__m_setImageProcessorInput_1__pO%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    ImageUnifierJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageUnifierJPanel_1 extends ActionListener
; jfield ImageUnifierJPanel_1 jouter
; jouter ImageUnifierJPanel_1 ImageUnifierJPanel
Function ImageUnifierJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageUnifierJPanel_1, jsize_ImageUnifierJPanel_1)
    ImageUnifierJPanel_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_1__u_jButton1ActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageUnifierJPanel_2 extends ActionListener
; jfield ImageUnifierJPanel_2 jouter
; jouter ImageUnifierJPanel_2 ImageUnifierJPanel
Function ImageUnifierJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageUnifierJPanel_2, jsize_ImageUnifierJPanel_2)
    ImageUnifierJPanel_2__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel_2__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_2__u_upJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageUnifierJPanel_3 extends ActionListener
; jfield ImageUnifierJPanel_3 jouter
; jouter ImageUnifierJPanel_3 ImageUnifierJPanel
Function ImageUnifierJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageUnifierJPanel_3, jsize_ImageUnifierJPanel_3)
    ImageUnifierJPanel_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_3__u_downJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageUnifierJPanel_4 extends ActionListener
; jfield ImageUnifierJPanel_4 jouter
; jouter ImageUnifierJPanel_4 ImageUnifierJPanel
Function ImageUnifierJPanel_4__clinit%()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageUnifierJPanel_4, jsize_ImageUnifierJPanel_4)
    ImageUnifierJPanel_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_4__u_fudgeItJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageUnifierJPanel_5 extends ActionListener
; jfield ImageUnifierJPanel_5 jouter
; jouter ImageUnifierJPanel_5 ImageUnifierJPanel
Function ImageUnifierJPanel_5__clinit%()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_5__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_5__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageUnifierJPanel_5, jsize_ImageUnifierJPanel_5)
    ImageUnifierJPanel_5__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel_5__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel_5__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_5__u_columnsJTextFieldActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageUnifierJPanel_6 extends PropertyChangeListener
; jfield ImageUnifierJPanel_6 jouter
; jouter ImageUnifierJPanel_6 ImageUnifierJPanel
Function ImageUnifierJPanel_6__clinit%()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_6__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_6__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageUnifierJPanel_6, jsize_ImageUnifierJPanel_6)
    ImageUnifierJPanel_6__uset_jouter(this, p_jouter)
    PropertyChangeListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel_6__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel_6__m_propertyChange_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_6__u_columnsJTextFieldPropertyChange_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageUnifierJPanel_7 extends KeyAdapter
; jfield ImageUnifierJPanel_7 jouter
; jouter ImageUnifierJPanel_7 ImageUnifierJPanel
Function ImageUnifierJPanel_7__clinit%()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_7__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_7__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageUnifierJPanel_7, jsize_ImageUnifierJPanel_7)
    ImageUnifierJPanel_7__uset_jouter(this, p_jouter)
    KeyAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel_7__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel_7__m_keyPressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_7__u_columnsJTextFieldKeyPressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_7__m_keyTyped_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_7__u_columnsJTextFieldKeyTyped_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageUnifierJPanel_8 extends ActionListener
; jfield ImageUnifierJPanel_8 jouter
; jouter ImageUnifierJPanel_8 ImageUnifierJPanel
Function ImageUnifierJPanel_8__clinit%()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_8__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_8__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageUnifierJPanel_8, jsize_ImageUnifierJPanel_8)
    ImageUnifierJPanel_8__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel_8__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel_8__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_8__u_rowsJTextFieldActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageUnifierJPanel_9 extends ActionListener
; jfield ImageUnifierJPanel_9 jouter
; jouter ImageUnifierJPanel_9 ImageUnifierJPanel
Function ImageUnifierJPanel_9__clinit%()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_9__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_9__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageUnifierJPanel_9, jsize_ImageUnifierJPanel_9)
    ImageUnifierJPanel_9__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel_9__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel_9__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_9__u_cellWidthJTextFieldActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageUnifierJPanel_10 extends ActionListener
; jfield ImageUnifierJPanel_10 jouter
; jouter ImageUnifierJPanel_10 ImageUnifierJPanel
Function ImageUnifierJPanel_10__clinit%()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_10__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_10__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageUnifierJPanel_10, jsize_ImageUnifierJPanel_10)
    ImageUnifierJPanel_10__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel_10__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel_10__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_10__u_cellHeightJTextFieldActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageUnifierJPanel_11 extends ActionListener
; jfield ImageUnifierJPanel_11 jouter
; jouter ImageUnifierJPanel_11 ImageUnifierJPanel
Function ImageUnifierJPanel_11__clinit%()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_11__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_11__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageUnifierJPanel_11, jsize_ImageUnifierJPanel_11)
    ImageUnifierJPanel_11__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel_11__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel_11__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_11__u_jButton2ActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageUnifierJPanel_12 extends ActionListener
; jfield ImageUnifierJPanel_12 jouter
; jouter ImageUnifierJPanel_12 ImageUnifierJPanel
Function ImageUnifierJPanel_12__clinit%()
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_12__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageUnifierJPanel_12__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageUnifierJPanel_12, jsize_ImageUnifierJPanel_12)
    ImageUnifierJPanel_12__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageUnifierJPanel_12__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageUnifierJPanel_12__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageUnifierJPanel_12__u_jButtonOrderActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_00cf8631774f0160 "Avg Image Ratio:"
; jstr jls_08a38277b0309070 "Down"
; jstr jls_258f49887ef8d14a "Up"
; jstr jls_259793af4d947c72 "Cell Height:"
; jstr jls_2955eeda289fa0d4 "Columns:"
; jstr jls_2bb0deb3ebebe502 "Cell Ratio:"
; jstr jls_35e072fb4db86bc6 "New File Path: "
; jstr jls_3644a684f98ea8fe "200"
; jstr jls_3e781360043bb69d "updateImageWithFudgedImages"
; jstr jls_4a4621e9147be57f "jButton1ActionPerformed"
; jstr jls_5619344f63ad9315 "Cell Width:"
; jstr jls_6f48438339a56415 "updateImage"
; jstr jls_7ef605fc8dba5425 "150"
; jstr jls_97ac414962995c80 "Fudge It!"
; jstr jls_a240fa27925a635b "Order"
; jstr jls_c774cf77635a9e9f "_Unified"
; jstr jls_c9cc8cce247e49ba "Save"
; jstr jls_d28e93a4ef00b2d3 "_By_"
; jstr jls_f29f2298322c60e6 "Rows:"

