; jpackage org.allbinary.image.gui
; jclass CreateIconImagesJPanel extends JPanel implements ImageProcessorInputCompositeInterface
; jfield CreateIconImagesJPanel logUtil commonStrings imageProcessorInput aboveJButton
Global CreateIconImagesJPanel__sinit% = 0
Function CreateIconImagesJPanel__clinit%()
    If (CreateIconImagesJPanel__sinit <> 0) Then
        Return 0
    EndIf
    CreateIconImagesJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function CreateIconImagesJPanel__initFields%(this%)
    CreateIconImagesJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CreateIconImagesJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CreateIconImagesJPanel__init_1%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%, l_numberStringArray%, l_index%, jfirst_N72981%, l_araster%
    l_imageProcessorInput = p_imageProcessorInput
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CreateIconImagesJPanel__initFields(this)
    CreateIconImagesJPanel__u_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CreateIconImagesJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    l_numberStringArray = jr_newArray(101)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_numberStringArray, 0, jr_strOfLong(($FFFFFFFF)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 1
    jfirst_N72981 = 1
    Repeat
        If (Not jfirst_N72981) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72981 = 0
        If (Not (l_index < 100)) Then
            Exit
        EndIf
        jr_aset(l_numberStringArray, l_index, jr_strOfLong(l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_araster = jm_getAlphaRaster_0(jr_aget(jm_getBufferedImageArray_0(CreateIconImagesJPanel__uget_imageProcessorInput(this)), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_araster = 0) Then
        jr_println(jr_str(jls_9037eb67f340ba28))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jr_println(jr_str(jls_b984de531d3a3e6e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CreateIconImagesJPanel__new_1%(p_imageProcessorInput%)
    Local this%
    CreateIconImagesJPanel__clinit()
    this = jnew(jcid_CreateIconImagesJPanel, jsize_CreateIconImagesJPanel)
    CreateIconImagesJPanel__init_1(this, p_imageProcessorInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CreateIconImagesJPanel__m_process_0%(this%)
    jm_start_0(CreateIconImagesJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CreateIconImagesJPanel__m_getImageProcessorInput_0%(this%)
    Return CreateIconImagesJPanel__uget_imageProcessorInput(this)
    Return 0
    Return 0
End Function
Function CreateIconImagesJPanel__m_setImageProcessorInput_1__pO%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    CreateIconImagesJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    Return 0
    Return 0
End Function
Function CreateIconImagesJPanel__m_initComponents_0%(this%)
    Local l_layout%
    CreateIconImagesJPanel__uset_aboveJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CreateIconImagesJPanel__uget_aboveJButton(this), jr_str(jls_b6ec7abeb6ae29cc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(CreateIconImagesJPanel__uget_aboveJButton(this), CreateIconImagesJPanel_2__new_1(this))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addGap_3__hIII(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_layout), CreateIconImagesJPanel__uget_aboveJButton(this)), 0, 335, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addComponent_1__hO(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), CreateIconImagesJPanel__uget_aboveJButton(this)), 286, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CreateIconImagesJPanel__m_aboveJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_process_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass CreateIconImagesJPanel_1 extends Thread
; jfield CreateIconImagesJPanel_1 jouter
; jouter CreateIconImagesJPanel_1 CreateIconImagesJPanel
Function CreateIconImagesJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function CreateIconImagesJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function CreateIconImagesJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_CreateIconImagesJPanel_1, jsize_CreateIconImagesJPanel_1)
    CreateIconImagesJPanel_1__uset_jouter(this, p_jouter)
    Thread__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CreateIconImagesJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CreateIconImagesJPanel_1__m_run_0%(this%)
    Local l_logUtil%, l_imageUtil%, l_stringMaker%, l_imageProcessorInput%, l_files%, l_iconWidthList%
    Local l_iconHeightList%, l_ANDROID%, l_IOS%, l_size%, l_width%, l_height%, l_index2%, jfirst_N73960%
    Local l_generatedBufferedImageArray%, l_imagePersistanceUtil%, l_index%, jfirst_N74241%
    Local l_filePath%, l_endIndex%, l_path%, l_newFilePath%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_imageUtil = ImageUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringMaker = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_imageProcessorInput = jm_getImageProcessorInput_0(CreateIconImagesJPanel_1__uget_jouter(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_files = jm_getFiles_0(l_imageProcessorInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_iconWidthList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_iconHeightList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hI(l_iconWidthList, 864)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hI(l_iconHeightList, 864)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_ANDROID = jr_str(jls_faf588eed14a98f6)
        l_IOS = jr_str(jls_b626de7db42552ce)
        l_size = jm_size_0(l_iconWidthList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_width = 0
        l_height = 0
        l_index2 = 0
        jfirst_N73960 = 1
        Repeat
            If (Not jfirst_N73960) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N73960 = 0
            If (Not (l_index2 < l_size)) Then
                Exit
            EndIf
            l_width = jm_intValue_0((jm_get_1__hI(l_iconWidthList, l_index2)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_height = jm_intValue_0((jm_get_1__hI(l_iconHeightList, l_index2)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_generatedBufferedImageArray = jm_createBufferedImage3_4__hUIIZ(l_imageUtil, jm_getBufferedImageArray_0(l_imageProcessorInput), l_width, l_height, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_imagePersistanceUtil = ImagePersistanceUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 0
            jfirst_N74241 = 1
            Repeat
                If (Not jfirst_N74241) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N74241 = 0
                If (Not (l_index < jr_alen(l_generatedBufferedImageArray))) Then
                    Exit
                EndIf
                l_filePath = jm_getAbsolutePath_0(jr_aget(l_files, l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_endIndex = String__m_lastIndexOfChar_1(l_filePath, 92)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_path = jm_substring_2__hII(l_filePath, 0, (l_endIndex + 1))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_path), l_ANDROID), l_width), jgetf__PNG(CanvasStrings__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_newFilePath = jm_toString_0(l_stringMaker)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_saveWithBatik_2__hUO(l_imagePersistanceUtil, AbFile__s_createAbFile_1__hS(l_newFilePath), jr_aget(l_generatedBufferedImageArray, l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_path), l_IOS), l_width), jgetf__PNG(CanvasStrings__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_newFilePath = jm_toString_0(l_stringMaker)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_saveWithBatik_2__hUO(l_imagePersistanceUtil, AbFile__s_createAbFile_1__hS(l_newFilePath), jr_aget(l_generatedBufferedImageArray, l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_repaint_0(jm_getParent_0(CreateIconImagesJPanel_1__uget_jouter(this)))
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(CreateIconImagesJPanel_1__uget_commonStrings(this)), this, jgetf_RUN(CreateIconImagesJPanel_1__uget_commonStrings(this)), l_e)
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
; jclass CreateIconImagesJPanel_2 extends ActionListener
; jfield CreateIconImagesJPanel_2 jouter
; jouter CreateIconImagesJPanel_2 CreateIconImagesJPanel
Function CreateIconImagesJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function CreateIconImagesJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function CreateIconImagesJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_CreateIconImagesJPanel_2, jsize_CreateIconImagesJPanel_2)
    CreateIconImagesJPanel_2__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CreateIconImagesJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CreateIconImagesJPanel_2__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    CreateIconImagesJPanel_2__u_aboveJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_9037eb67f340ba28 "there is no Alpha channel!!!!!!!!!"
; jstr jls_b626de7db42552ce "ios-icon-"
; jstr jls_b6ec7abeb6ae29cc "Process"
; jstr jls_b984de531d3a3e6e "Alpha channel found !"
; jstr jls_faf588eed14a98f6 "android-icon-"

