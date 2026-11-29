; jpackage org.allbinary.business.backup
; jclass BlisketBackupFactory extends Object
; jfield BlisketBackupFactory logUtil stringUtil commonStrings directory
Global BlisketBackupFactory__sinit% = 0
Global BlisketBackupFactory__sv_instance% = 0
Function BlisketBackupFactory__sget_instance%()
    BlisketBackupFactory__clinit()
    Return BlisketBackupFactory__sv_instance
    Return 0
End Function
Function BlisketBackupFactory__sset_instance%(v%)
    BlisketBackupFactory__clinit()
    BlisketBackupFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BlisketBackupFactory__clinit%()
    If (BlisketBackupFactory__sinit <> 0) Then
        Return 0
    EndIf
    BlisketBackupFactory__sinit = 1
    Object__clinit()
    BlisketBackupFactory__sv_instance = BlisketBackupFactory__new_0()
    Return 0
    Return 0
End Function
Function BlisketBackupFactory__initFields%(this%)
    BlisketBackupFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BlisketBackupFactory__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BlisketBackupFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BlisketBackupFactory__uset_directory(this, Directory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BlisketBackupFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BlisketBackupFactory__initFields(this)
    Return 0
End Function
Function BlisketBackupFactory__new_0%()
    Local this%
    BlisketBackupFactory__clinit()
    this = jnew(jcid_BlisketBackupFactory, jsize_BlisketBackupFactory)
    BlisketBackupFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BlisketBackupFactory__s_getInstance_0%()
    BlisketBackupFactory__clinit()
    Return BlisketBackupFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BlisketBackupFactory__m_getFileBasicArrayList_1__pS%(this%, p_pathString%)
    Local l_pathString%, l_path%, l_file%
    l_pathString = p_pathString
    l_path = AbPath__new_2(l_pathString, jgetf_EMPTY_STRING(BlisketBackupFactory__uget_stringUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = AbFile__s_createAbFileFromAbPath_1__hO(l_path)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_search_2__hOZ(BlisketBackupFactory__uget_directory(this), l_file, 1)
    Return 0
    Return 0
End Function
Function BlisketBackupFactory__m_backup_0%(this%)
    Local l_stringBuffer%, l_backupPath%, l_path%, l_fileBasicArrayList%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(BlisketBackupFactory__uget_logUtil(this), jgetf_START(BlisketBackupFactory__uget_commonStrings(this)), this, jr_str(jls_a1996b8bdb39c650))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_BACKUP_PATH(PATH_GLOBALS__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_backupPath = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_path = AbPath__new_2(l_backupPath, jgetf_EMPTY_STRING(BlisketBackupFactory__uget_stringUtil(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileBasicArrayList = jm_getFileBasicArrayList_1__hS(this, l_backupPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_backup_2__hOS(this, l_fileBasicArrayList, jr_concat(jm_toFileSystemString_0(l_path), jr_str(jls_5478e7dc73b0cdaf)))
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
        jm_put_4__hSOSU(BlisketBackupFactory__uget_logUtil(this), jgetf_EXCEPTION(BlisketBackupFactory__uget_commonStrings(this)), this, jr_str(jls_a1996b8bdb39c650), l_e)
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
Function BlisketBackupFactory__m_backupViews_0%(this%)
    Local l_stringBuffer%, l_backupPath%, l_path%, l_fileBasicArrayList%, l_storeFrontsEntity%
    Local l_storeFrontNamesBasicArrayList%, l_size%, l_nextStore%, l_viewsPath%, l_index%, jfirst_N75444%
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(BlisketBackupFactory__uget_logUtil(this), jgetf_START(BlisketBackupFactory__uget_commonStrings(this)), this, jr_str(jls_4b9926eadd76c58d))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_BACKUP_PATH(PATH_GLOBALS__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_backupPath = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_path = AbPath__new_2(l_backupPath, jgetf_EMPTY_STRING(BlisketBackupFactory__uget_stringUtil(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileBasicArrayList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeFrontsEntity = jm_getStoreFrontsEntityInstance_0(StoreFrontsEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeFrontNamesBasicArrayList = jm_getStoreFrontNames_0(l_storeFrontsEntity)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_storeFrontNamesBasicArrayList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nextStore = 0
        l_viewsPath = 0
        l_index = 0
        jfirst_N75444 = 1
        Repeat
            If (Not jfirst_N75444) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N75444 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_nextStore = jm_get_1__hI(l_storeFrontNamesBasicArrayList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_VIEWS_PATH(PATH_GLOBALS__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_nextStore)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_viewsPath = jm_toString_0(l_stringBuffer)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5082c15809a23a82))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_nextStore)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_2f2dcc8d6aeba326))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_viewsPath)
            If (jexc <> 0) Then
                Exit
            EndIf
            PreLogUtil__s_put_3__hSOS(jm_toString_0(l_stringBuffer), this, jr_str(jls_4b9926eadd76c58d))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addAllList_1__hO(l_fileBasicArrayList, jm_getFileBasicArrayList_1__hS(this, l_viewsPath))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_backup_2__hOS(this, l_fileBasicArrayList, jr_concat(jm_toFileSystemString_0(l_path), jr_str(jls_f09dd19c4d47937d)))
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
        jm_put_4__hSOSU(BlisketBackupFactory__uget_logUtil(this), jgetf_EXCEPTION(BlisketBackupFactory__uget_commonStrings(this)), this, jr_str(jls_4b9926eadd76c58d), l_e)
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
Function BlisketBackupFactory__m_backupResources_0%(this%)
    Local l_stringBuffer%, l_backupPath%, l_path%, l_fileBasicArrayList%, l_storeFrontsEntity%
    Local l_storeFrontNamesBasicArrayList%, l_size%, l_nextStore%, l_storeFrontInterface%, l_resourcesPath%
    Local l_index%, jfirst_N76794%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(BlisketBackupFactory__uget_logUtil(this), jgetf_START(BlisketBackupFactory__uget_commonStrings(this)), this, jr_str(jls_a0b2666bbab81915))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_BACKUP_PATH(PATH_GLOBALS__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_backupPath = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_path = AbPath__new_2(l_backupPath, jgetf_EMPTY_STRING(BlisketBackupFactory__uget_stringUtil(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileBasicArrayList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeFrontsEntity = jm_getStoreFrontsEntityInstance_0(StoreFrontsEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeFrontNamesBasicArrayList = jm_getStoreFrontNames_0(l_storeFrontsEntity)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_storeFrontNamesBasicArrayList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nextStore = 0
        l_storeFrontInterface = 0
        l_resourcesPath = 0
        l_index = 0
        jfirst_N76794 = 1
        Repeat
            If (Not jfirst_N76794) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N76794 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_nextStore = jm_get_1__hI(l_storeFrontNamesBasicArrayList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_storeFrontInterface = jm_getStoreFrontInterface_1__hS(l_storeFrontsEntity, l_nextStore)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getCurrentHostNamePath_0(l_storeFrontInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getCategoryPath_0(l_storeFrontInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_resourcesPath = jm_toString_0(l_stringBuffer)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_68178035737b874a))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_nextStore)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_2f2dcc8d6aeba326))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_resourcesPath)
            If (jexc <> 0) Then
                Exit
            EndIf
            PreLogUtil__s_put_3__hSOS(jm_toString_0(l_stringBuffer), this, jr_str(jls_a0b2666bbab81915))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addAllList_1__hO(l_fileBasicArrayList, jm_getFileBasicArrayList_1__hS(this, l_resourcesPath))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_backup_2__hOS(this, l_fileBasicArrayList, jr_concat(jm_toFileSystemString_0(l_path), jr_str(jls_3961e3caae0b8aac)))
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
        jm_put_4__hSOSU(BlisketBackupFactory__uget_logUtil(this), jgetf_EXCEPTION(BlisketBackupFactory__uget_commonStrings(this)), this, jr_str(jls_a0b2666bbab81915), l_e)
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
Function BlisketBackupFactory__m_backupJsps_0%(this%)
    Local l_stringBuffer%, l_backupPath%, l_path%, l_fileBasicArrayList%, l_storeFrontsEntity%
    Local l_storeFrontNamesBasicArrayList%, l_size%, l_nextStore%, l_index%, jfirst_N78134%
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(BlisketBackupFactory__uget_logUtil(this), jgetf_START(BlisketBackupFactory__uget_commonStrings(this)), this, jr_str(jls_e090a245338cf31c))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_BACKUP_PATH(PATH_GLOBALS__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_backupPath = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_path = AbPath__new_2(l_backupPath, jgetf_EMPTY_STRING(BlisketBackupFactory__uget_stringUtil(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileBasicArrayList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeFrontsEntity = jm_getStoreFrontsEntityInstance_0(StoreFrontsEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeFrontNamesBasicArrayList = jm_getStoreFrontNames_0(l_storeFrontsEntity)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_storeFrontNamesBasicArrayList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nextStore = 0
        l_index = 0
        jfirst_N78134 = 1
        Repeat
            If (Not jfirst_N78134) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N78134 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_nextStore = jm_get_1__hI(l_storeFrontNamesBasicArrayList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_c273d614f51328da), l_nextStore), this, jr_str(jls_e090a245338cf31c))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_nextStore)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addAllList_1__hO(l_fileBasicArrayList, jm_getFileBasicArrayList_1__hS(this, jm_toString_0(l_stringBuffer)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_backup_2__hOS(this, l_fileBasicArrayList, jr_concat(jm_toFileSystemString_0(l_path), jr_str(jls_8391a288a5a0eae0)))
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
        jm_put_4__hSOSU(BlisketBackupFactory__uget_logUtil(this), jgetf_EXCEPTION(BlisketBackupFactory__uget_commonStrings(this)), this, jr_str(jls_e090a245338cf31c), l_e)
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
Function BlisketBackupFactory__m_backup_2__pOS%(this%, p_fileBasicArrayList%, p_zipFile%)
    Local l_fileBasicArrayList%, l_zipFile%, l_stringBuffer%, jt_0%, l_e%
    l_fileBasicArrayList = p_fileBasicArrayList
    l_zipFile = p_zipFile
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_9334de0a6a17b885))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_zipFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_1828b8753d816332))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_fileBasicArrayList))
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_e62ff7258ea2163f), jm_toString_0(l_stringBuffer)), this, jr_str(jls_a1996b8bdb39c650))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_create_2__hSO(ZipFileUtil__s_getInstance_0(), l_zipFile, l_fileBasicArrayList)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(BlisketBackupFactory__uget_logUtil(this), jr_str(jls_132d0b05799b3bf4), this, jr_str(jls_a1996b8bdb39c650))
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
        jm_put_4__hSOSU(BlisketBackupFactory__uget_logUtil(this), jgetf_EXCEPTION(BlisketBackupFactory__uget_commonStrings(this)), this, jr_str(jls_a1996b8bdb39c650), l_e)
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
; jstr jls_132d0b05799b3bf4 "Created Backup Zip File"
; jstr jls_1828b8753d816332 " BasicArrayList: "
; jstr jls_2f2dcc8d6aeba326 " from: "
; jstr jls_3961e3caae0b8aac "backupResources.zip"
; jstr jls_4b9926eadd76c58d "backupViews()"
; jstr jls_5082c15809a23a82 "Backup Store Views: "
; jstr jls_5478e7dc73b0cdaf "backup.zip"
; jstr jls_68178035737b874a "Backup Store Resrouces: "
; jstr jls_8391a288a5a0eae0 "backupJsps.zip"
; jstr jls_9334de0a6a17b885 "ZipFile: "
; jstr jls_a0b2666bbab81915 "backupResources()"
; jstr jls_a1996b8bdb39c650 "backup()"
; jstr jls_c273d614f51328da "Backup Store Jsps: "
; jstr jls_e090a245338cf31c "backupJsps()"
; jstr jls_e62ff7258ea2163f "Creating Backup Zip File: "
; jstr jls_f09dd19c4d47937d "backupViews.zip"

