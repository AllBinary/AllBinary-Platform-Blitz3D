; jpackage org.allbinary.media.image
; jclass ImagePersistanceUtil extends Object
; jfield ImagePersistanceUtil logUtil commonStrings
Global ImagePersistanceUtil__sinit% = 0
Global ImagePersistanceUtil__sv_instance% = 0
Function ImagePersistanceUtil__sget_instance%()
    ImagePersistanceUtil__clinit()
    Return ImagePersistanceUtil__sv_instance
    Return 0
End Function
Function ImagePersistanceUtil__sset_instance%(v%)
    ImagePersistanceUtil__clinit()
    ImagePersistanceUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImagePersistanceUtil__clinit%()
    If (ImagePersistanceUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImagePersistanceUtil__sinit = 1
    Object__clinit()
    ImagePersistanceUtil__sv_instance = ImagePersistanceUtil__new_0()
    Return 0
    Return 0
End Function
Function ImagePersistanceUtil__initFields%(this%)
    ImagePersistanceUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImagePersistanceUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImagePersistanceUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImagePersistanceUtil__initFields(this)
    Return 0
End Function
Function ImagePersistanceUtil__new_0%()
    Local this%
    ImagePersistanceUtil__clinit()
    this = jnew(jcid_ImagePersistanceUtil, jsize_ImagePersistanceUtil)
    ImagePersistanceUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImagePersistanceUtil__s_getInstance_0%()
    ImagePersistanceUtil__clinit()
    Return ImagePersistanceUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImagePersistanceUtil__m_saveWithBatik_2__pOO%(this%, p_file%, p_bufferedImage%)
    Local l_file%, l_bufferedImage%, l_batikPNGImageWriter%, l_fileOutputStream%, jsave_N69321%
    l_file = p_file
    l_bufferedImage = p_bufferedImage
    l_batikPNGImageWriter = PNGImageWriter__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fileOutputStream = AbFileOutputStream__s_createFromAbFile_1__hO(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_writeImage_2__hOO(l_batikPNGImageWriter, l_bufferedImage, l_fileOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jsave_N69321 = jexc
    jexc = 0
    jm_flush_0(l_fileOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_1__hO(StreamUtil__s_getInstance_0(), l_fileOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N69321
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ImagePersistanceUtil__uget_logUtil(this), jr_concat(jr_str(jls_ce9d50e5bd6d62ad), jm_getAbsolutePath_0(l_file)), this, jgetf_SAVE(ImagePersistanceUtil__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImagePersistanceUtil__m_saveWithImageIO_2__pSO%(this%, p_filePath%, p_bufferedImage%)
    Local l_filePath%, l_bufferedImage%
    l_filePath = p_filePath
    l_bufferedImage = p_bufferedImage
    jm_saveWithImageIO_2__hOO(this, File__new_1(l_filePath), l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImagePersistanceUtil__m_saveWithImageIO_2__pOO%(this%, p_file%, p_bufferedImage%)
    Local l_file%, l_bufferedImage%, l_writer%, l_ios%, l_iter%, l_iwp%, jt_0%, l_e%, jsave_N69786%
    Local jt_1%, jt_2%, l_e2%
    l_file = p_file
    l_bufferedImage = p_bufferedImage
    l_writer = 0
    l_ios = 0
    Repeat
        l_iter = ImageIO__s_getImageWritersByFormatName_1__hS(jr_str(jls_ab4f3ccba74857c5))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_hasNext_0(l_iter) = 0) Then
            jm_putF_3__hSOS(ImagePersistanceUtil__uget_logUtil(this), jr_str(jls_9af4906e47e9b543), this, jgetf_SAVE(ImagePersistanceUtil__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_writer = jm_next_0(l_iter)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_ios = ImageIO__s_createImageOutputStream_1__hO(l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setOutput_1__hO(l_writer, l_ios)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_iwp = jm_getDefaultWriteParam_0(l_writer)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setCompressionMode_1__hU(l_iwp, ImageWriteParam__sget_MODE_EXPLICIT())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setCompressionQuality_1__hD(l_iwp, 1064514355)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_write_3__hNOO(l_writer, 0, IIOImage__new_3(l_bufferedImage, 0, 0), l_iwp)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(ImagePersistanceUtil__uget_logUtil(this), jr_concat(jr_str(jls_ce9d50e5bd6d62ad), jm_getAbsolutePath_0(l_file)), this, jgetf_SAVE(ImagePersistanceUtil__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(ImagePersistanceUtil__uget_logUtil(this), jgetf_EXCEPTION(ImagePersistanceUtil__uget_commonStrings(this)), this, jgetf_SAVE(ImagePersistanceUtil__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N69786 = jexc
    jexc = 0
    Repeat
        If (l_ios <> 0) Then
            jm_flush_0(l_ios)
            If (jexc <> 0) Then
                Exit
            EndIf
            Repeat
                If (l_ios <> 0) Then
                    jm_putF_3__hSOS(ImagePersistanceUtil__uget_logUtil(this), jm_toString_0(l_ios), l_ios, jgetf_CLOSE(ImagePersistanceUtil__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_close_0(l_ios)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                Exit
            Forever
            jt_1 = (jexc <> 0)
            If jt_1 Then
                jt_1 = (jr_catch(jcid_Exception))
            EndIf
            If jt_1 Then
                l_e = jexc
                jexc = 0
                jm_put_4__hSOSU(ImagePersistanceUtil__uget_logUtil(this), jgetf_EXCEPTION(ImagePersistanceUtil__uget_commonStrings(this)), l_ios, jgetf_CLOSE(ImagePersistanceUtil__uget_commonStrings(this)), l_e)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_writer <> 0) Then
            jm_dispose_0(l_writer)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_IOException))
    EndIf
    If jt_2 Then
        l_e2 = jexc
        jexc = 0
        jm_put_4__hSOSU(ImagePersistanceUtil__uget_logUtil(this), jgetf_EXCEPTION(ImagePersistanceUtil__uget_commonStrings(this)), this, jgetf_SAVE(ImagePersistanceUtil__uget_commonStrings(this)), l_e2)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N69786
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_9af4906e47e9b543 "Unable to save image to jpeg file type."
; jstr jls_ab4f3ccba74857c5 "jpeg"
; jstr jls_ce9d50e5bd6d62ad "Wrote Image: "

