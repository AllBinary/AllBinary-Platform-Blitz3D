; jpackage views.admin.inventory
; jclass InventoryUploadMediaUtil extends Object
; jfield InventoryUploadMediaUtil logUtil mediaUtil LARGEWIDTH LARGEHEIGHT MEDIUMWIDTH MEDIUMHEIGHT SMALLWIDTH SMALLHEIGHT SMALL MEDIUM LARGE storeFrontInterface itemInterface
Global InventoryUploadMediaUtil__sinit% = 0
Function InventoryUploadMediaUtil__clinit%()
    If (InventoryUploadMediaUtil__sinit <> 0) Then
        Return 0
    EndIf
    InventoryUploadMediaUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InventoryUploadMediaUtil__initFields%(this%)
    InventoryUploadMediaUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryUploadMediaUtil__uset_mediaUtil(this, MediaUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryUploadMediaUtil__uset_LARGEWIDTH(this, 1024)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryUploadMediaUtil__uset_LARGEHEIGHT(this, 1024)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryUploadMediaUtil__uset_MEDIUMWIDTH(this, 256)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryUploadMediaUtil__uset_MEDIUMHEIGHT(this, 256)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryUploadMediaUtil__uset_SMALLWIDTH(this, 128)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryUploadMediaUtil__uset_SMALLHEIGHT(this, 128)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryUploadMediaUtil__uset_SMALL(this, jr_str(jls_2660064e68655415))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryUploadMediaUtil__uset_MEDIUM(this, jr_str(jls_87f8a6ab85c9ced3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryUploadMediaUtil__uset_LARGE(this, jr_str(jls_3a69b34ce86dacb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryUploadMediaUtil__init_2%(this%, p_storeFrontInterface%, p_itemInterface%)
    Local l_storeFrontInterface%, l_itemInterface%
    l_storeFrontInterface = p_storeFrontInterface
    l_itemInterface = p_itemInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryUploadMediaUtil__initFields(this)
    InventoryUploadMediaUtil__uset_storeFrontInterface(this, l_storeFrontInterface)
    InventoryUploadMediaUtil__uset_itemInterface(this, l_itemInterface)
    Return 0
    Return 0
End Function
Function InventoryUploadMediaUtil__new_2%(p_storeFrontInterface%, p_itemInterface%)
    Local this%
    InventoryUploadMediaUtil__clinit()
    this = jnew(jcid_InventoryUploadMediaUtil, jsize_InventoryUploadMediaUtil)
    InventoryUploadMediaUtil__init_2(this, p_storeFrontInterface, p_itemInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryUploadMediaUtil__m_saveFiles_3__pASO%(this%, p_byteArray%, p_fileName%, p_mediaData%)
    Local l_byteArray%, l_fileName%, l_mediaData%, l_fileUtil%, l_stringBuffer%, l_fullPath%
    Local l_imageDirectoryFile%, l_originalImageFile%, l_uploadMedia%, jt_0%, l_isMediaSupported%
    Local l_defaultMediaData%, l_isMediaResizable%, l_isConvertable%, l_smallImageFile%, l_mediumImageFile%
    Local l_largeImageFile%, l_commonStrings%
    l_byteArray = p_byteArray
    l_fileName = p_fileName
    l_mediaData = p_mediaData
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(InventoryUploadMediaUtil__uget_logUtil(this), jr_concat(jr_str(jls_e1181c1326d720d0), l_fileName), this, jr_str(jls_957a9036d9e1cc5d))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_fileName) <> 0) Then
        jthrow(Exception__new_1(jr_str(jls_f434b6b0d16846cb)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_fileUtil = FileUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getCurrentHostNamePath_0(InventoryUploadMediaUtil__uget_storeFrontInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getCategory_0(InventoryUploadMediaUtil__uget_itemInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fullPath = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageDirectoryFile = AbFile__s_createAbFile_1__hS(l_fullPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDirectory_0(l_imageDirectoryFile) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_e6eafc4da1df1a2b)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_fullPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_mediaData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_originalImageFile = AbFile__s_createAbFile_1__hS(jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(InventoryUploadMediaUtil__uget_logUtil(this), jr_concat(jr_str(jls_f83ee31016b41d95), jr_strOf(l_originalImageFile)), this, jr_str(jls_957a9036d9e1cc5d))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_createNewFile_0(l_originalImageFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_2__hOO(l_fileUtil, ByteArrayInputStream__new_1(l_byteArray), l_originalImageFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_uploadMedia = UploadMediaSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isWriterSupported_1__hS(l_uploadMedia, jm_getName_0(l_mediaData)) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isReaderSupported_1__hS(l_uploadMedia, jm_getName_0(l_mediaData)) <> 0)
    EndIf
    l_isMediaSupported = jt_0
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_fa572bde3769c877))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(l_mediaData))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_31175ddc2fd58586))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendboolean_1__hZ(l_stringBuffer, l_isMediaSupported)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(InventoryUploadMediaUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_957a9036d9e1cc5d))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_defaultMediaData = MediaData__s_getDefault_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFileNames_1__hS(this, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isMediaSupported <> 0) Then
        l_isMediaResizable = jm_isWriterMedia_2__hSS(l_uploadMedia, jm_getName_0(l_mediaData), jgetf_RESIZABLE_MEDIA(MediaTypeData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_9097cb0bbfa4bc61))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_mediaData))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_aebfd628daa97b87))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendboolean_1__hZ(l_stringBuffer, jm_isSupported_1__hS(l_uploadMedia, jm_getName_0(l_mediaData)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_b9f614c6e0856846))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendboolean_1__hZ(l_stringBuffer, l_isMediaResizable)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(InventoryUploadMediaUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_957a9036d9e1cc5d))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (l_isMediaResizable <> 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(InventoryUploadMediaUtil__uget_logUtil(this), jr_concat(jr_str(jls_ccd5b478c5a0dda2), jm_getSmallImage_0(InventoryUploadMediaUtil__uget_itemInterface(this))), this, jr_str(jls_957a9036d9e1cc5d))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jm_saveImageFile_6__hOSSOII(InventoryUploadMediaUtil__uget_mediaUtil(this), l_originalImageFile, jm_getSmallImage_0(InventoryUploadMediaUtil__uget_itemInterface(this)), l_fullPath, l_mediaData, InventoryUploadMediaUtil__uget_SMALLWIDTH(this), InventoryUploadMediaUtil__uget_SMALLHEIGHT(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_saveImageFile_6__hOSSOII(InventoryUploadMediaUtil__uget_mediaUtil(this), l_originalImageFile, jm_getMediumImage_0(InventoryUploadMediaUtil__uget_itemInterface(this)), l_fullPath, l_mediaData, InventoryUploadMediaUtil__uget_MEDIUMWIDTH(this), InventoryUploadMediaUtil__uget_MEDIUMHEIGHT(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_saveImageFile_6__hOSSOII(InventoryUploadMediaUtil__uget_mediaUtil(this), l_originalImageFile, jm_getLargeImage_0(InventoryUploadMediaUtil__uget_itemInterface(this)), l_fullPath, l_mediaData, InventoryUploadMediaUtil__uget_LARGEWIDTH(this), InventoryUploadMediaUtil__uget_LARGEHEIGHT(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_isConvertable = jm_isConvertableTo_1__hO(l_mediaData, l_defaultMediaData)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_259c87eb458cd2db))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getName_0(l_defaultMediaData))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_633ffdcfc6dc826c))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getName_0(l_mediaData))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_cacc840343cd4f81))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendboolean_1__hZ(l_stringBuffer, l_isConvertable)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(InventoryUploadMediaUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_957a9036d9e1cc5d))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            If (l_isConvertable <> 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(InventoryUploadMediaUtil__uget_logUtil(this), jr_concat(jr_str(jls_ccd5b478c5a0dda2), jm_getSmallImage_0(InventoryUploadMediaUtil__uget_itemInterface(this))), this, jr_str(jls_957a9036d9e1cc5d))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
                jm_saveImageFile_6__hOSSOII(InventoryUploadMediaUtil__uget_mediaUtil(this), l_originalImageFile, jm_getSmallImage_0(InventoryUploadMediaUtil__uget_itemInterface(this)), l_fullPath, l_defaultMediaData, InventoryUploadMediaUtil__uget_SMALLWIDTH(this), InventoryUploadMediaUtil__uget_SMALLHEIGHT(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_saveImageFile_6__hOSSOII(InventoryUploadMediaUtil__uget_mediaUtil(this), l_originalImageFile, jm_getMediumImage_0(InventoryUploadMediaUtil__uget_itemInterface(this)), l_fullPath, l_defaultMediaData, InventoryUploadMediaUtil__uget_MEDIUMWIDTH(this), InventoryUploadMediaUtil__uget_MEDIUMHEIGHT(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_saveImageFile_6__hOSSOII(InventoryUploadMediaUtil__uget_mediaUtil(this), l_originalImageFile, jm_getLargeImage_0(InventoryUploadMediaUtil__uget_itemInterface(this)), l_fullPath, l_defaultMediaData, InventoryUploadMediaUtil__uget_LARGEWIDTH(this), InventoryUploadMediaUtil__uget_LARGEHEIGHT(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                l_smallImageFile = AbFile__s_createAbFile_1__hS(jm_getSmallImage_0(InventoryUploadMediaUtil__uget_itemInterface(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_createNewFile_0(l_smallImageFile)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_write_2__hOO(l_fileUtil, ByteArrayInputStream__new_1(l_byteArray), l_smallImageFile)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_mediumImageFile = AbFile__s_createAbFile_1__hS(jm_getMediumImage_0(InventoryUploadMediaUtil__uget_itemInterface(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_createNewFile_0(l_smallImageFile)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_write_2__hOO(l_fileUtil, ByteArrayInputStream__new_1(l_byteArray), l_mediumImageFile)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_largeImageFile = AbFile__s_createAbFile_1__hS(jm_getSmallImage_0(InventoryUploadMediaUtil__uget_itemInterface(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_createNewFile_0(l_largeImageFile)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_write_2__hOO(l_fileUtil, ByteArrayInputStream__new_1(l_byteArray), l_largeImageFile)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_CATEGORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(InventoryUploadMediaUtil__uget_logUtil(this), jgetf_END(l_commonStrings), this, jr_str(jls_957a9036d9e1cc5d))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return InventoryUploadMediaUtil__uget_itemInterface(this)
    Return 0
    Return 0
End Function
Function InventoryUploadMediaUtil__m_setFileNames_1__pS%(this%, p_fileName%)
    Local l_fileName%, l_stringBuffer%, l_END%, l_newImageFileName%
    l_fileName = p_fileName
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getId_0(InventoryUploadMediaUtil__uget_itemInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(MediaData__s_getDefault_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_END = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InventoryUploadMediaUtil__uget_SMALL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_END)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newImageFileName = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSmallImage_1__hS(InventoryUploadMediaUtil__uget_itemInterface(this), l_newImageFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InventoryUploadMediaUtil__uget_MEDIUM(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_END)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newImageFileName = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMediumImage_1__hS(InventoryUploadMediaUtil__uget_itemInterface(this), l_newImageFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InventoryUploadMediaUtil__uget_LARGE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_END)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newImageFileName = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLargeImage_1__hS(InventoryUploadMediaUtil__uget_itemInterface(this), l_newImageFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_259c87eb458cd2db "Converting: "
; jstr jls_2660064e68655415 "Small"
; jstr jls_31175ddc2fd58586 " supported: "
; jstr jls_3a69b34ce86dacb2 "Large"
; jstr jls_633ffdcfc6dc826c " into "
; jstr jls_87f8a6ab85c9ced3 "Medium"
; jstr jls_9097cb0bbfa4bc61 "Is "
; jstr jls_957a9036d9e1cc5d "saveFiles()"
; jstr jls_aebfd628daa97b87 " Image Resize Supported:"
; jstr jls_b9f614c6e0856846 " WriterMedia: "
; jstr jls_cacc840343cd4f81 " if Convertable is it: "
; jstr jls_ccd5b478c5a0dda2 "Saving Small Image: "
; jstr jls_e1181c1326d720d0 "Start FileName: "
; jstr jls_e6eafc4da1df1a2b "Unable to save file to non existant directory"
; jstr jls_f434b6b0d16846cb "Image File Name Was Null"
; jstr jls_f83ee31016b41d95 "Saving Original Image: "
; jstr jls_fa572bde3769c877 "Is Image Type: "

