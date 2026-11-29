; jpackage org.allbinary.logic.visual.media
; jclass MediaUtil extends Object
; jfield MediaUtil logUtil
Global MediaUtil__sinit% = 0
Global MediaUtil__sv_instance% = 0
Function MediaUtil__sget_instance%()
    MediaUtil__clinit()
    Return MediaUtil__sv_instance
    Return 0
End Function
Function MediaUtil__sset_instance%(v%)
    MediaUtil__clinit()
    MediaUtil__sv_instance = v
    Return v
    Return 0
End Function
Function MediaUtil__clinit%()
    If (MediaUtil__sinit <> 0) Then
        Return 0
    EndIf
    MediaUtil__sinit = 1
    Object__clinit()
    MediaUtil__sv_instance = MediaUtil__new_0()
    Return 0
    Return 0
End Function
Function MediaUtil__initFields%(this%)
    MediaUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MediaUtil__s_getInstance_0%()
    MediaUtil__clinit()
    Return MediaUtil__sget_instance()
    Return 0
    Return 0
End Function
Function MediaUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaUtil__initFields(this)
    Return 0
    Return 0
End Function
Function MediaUtil__new_0%()
    Local this%
    MediaUtil__clinit()
    this = jnew(jcid_MediaUtil, jsize_MediaUtil)
    MediaUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MediaUtil__m_saveImageFile_6__pOSSOII%(this%, p_originalImageFile%, p_newImageFileName%, p_category%, p_mediaData%, p_newWidth%, p_newHeight%)
    Local l_originalImageFile%, l_newImageFileName%, l_category%, l_mediaData%, l_newWidth%
    Local l_newHeight%, jt_0%, l_bufferedImage%, l_hashMap%, l_imageFile%, l_imageUtil%, l_newBufferedImage%
    Local l_isWritten%, l_commonLabels%, l_stringBuffer%
    l_originalImageFile = p_originalImageFile
    l_newImageFileName = p_newImageFileName
    l_category = p_category
    l_mediaData = p_mediaData
    l_newWidth = p_newWidth
    l_newHeight = p_newHeight
    jt_0 = (l_originalImageFile = 0)
    If Not jt_0 Then
        jt_0 = (jm_isFile_0(l_originalImageFile) = 0)
    EndIf
    If jt_0 Then
        jthrow(Exception__new_1(jr_str(jls_3d9260f3944bf084)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_bufferedImage = ImageIOUtil__s_read_1__hO(l_originalImageFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_bufferedImage = 0) Then
        jthrow(Exception__new_1(jr_str(jls_628fe0e64fb9bb50)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_hashMap = jm_getImageBufferPropertyHashMap_1__hO(this, l_bufferedImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(MediaUtil__uget_logUtil(this), jr_concat(jr_str(jls_f64db793e553566d), jm_toString_0(l_hashMap)), this, jr_str(jls_246342f0207506af))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_imageFile = AbFile__s_createAbFile_1__hS(jr_concat(l_category, l_newImageFileName))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_createNewFile_0(l_imageFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageUtil = ImageUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newBufferedImage = jm_createBufferedImageForSave_3__hOII(l_imageUtil, l_bufferedImage, l_newWidth, l_newHeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_isWritten = ImageIOUtil__s_write_3__hOSO(l_newBufferedImage, jm_getName_0(l_mediaData), l_imageFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isWritten = 0) Then
        jthrow(Exception__new_1(jr_str(jls_86f7ebebd7f05d3e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonLabels = CommonLabels__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_4f3207695dbce547))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_originalImageFile))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_b461b227077bf530))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_newImageFileName)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_30b561b6079fecc7))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_category)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_eeb587b953f9e0aa))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(l_mediaData))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jr_str(jls_e152ef6524e6822e)), jgetf_WIDTH_LABEL(l_commonLabels))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_newWidth)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jr_str(jls_e152ef6524e6822e)), jgetf_HEIGHT_LABEL(l_commonLabels))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_newHeight)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_8535183e2a911c1c))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendlong_1__hI(l_stringBuffer, jm_length_0(l_originalImageFile))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_b720107c7e8b209c))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendlong_1__hI(l_stringBuffer, jm_length_0(l_imageFile))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(MediaUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_246342f0207506af))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MediaUtil__s_getImageBufferPropertyHashMap_1__pO%(p_bufferedImage%)
    Local l_bufferedImage%, l_hashMap%, l_propertyStringArray%, l_index%, jfirst_N73765%, l_propertyObject%
    MediaUtil__clinit()
    l_bufferedImage = p_bufferedImage
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_propertyStringArray = jm_getPropertyNames_0(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_propertyStringArray <> 0) Then
        l_index = 0
        jfirst_N73765 = 1
        Repeat
            If (Not jfirst_N73765) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N73765 = 0
            If (Not (l_index < jr_alen(l_propertyStringArray))) Then
                Exit
            EndIf
            l_propertyObject = jm_getProperty_1__hS(l_bufferedImage, jr_aget(l_propertyStringArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSS(l_hashMap, jr_aget(l_propertyStringArray, l_index), jm_toString_0(l_propertyObject))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
; jstr jls_246342f0207506af "saveImageFile()"
; jstr jls_30b561b6079fecc7 "~000ACategory: "
; jstr jls_3d9260f3944bf084 "Original Image File Does Not Exist."
; jstr jls_4f3207695dbce547 "Get Path: "
; jstr jls_628fe0e64fb9bb50 "Unable to find ImageReader for this file."
; jstr jls_8535183e2a911c1c "~000AFile Length: "
; jstr jls_86f7ebebd7f05d3e "Unable to write."
; jstr jls_b461b227077bf530 "~000ANewImageFileName: "
; jstr jls_b720107c7e8b209c "~000ANew File Length: "
; jstr jls_e152ef6524e6822e "~000ANew"
; jstr jls_eeb587b953f9e0aa "~000ASave File Type: "
; jstr jls_f64db793e553566d "Image Properties: "

