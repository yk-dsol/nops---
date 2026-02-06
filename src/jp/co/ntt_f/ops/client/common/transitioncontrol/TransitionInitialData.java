package jp.co.ntt_f.ops.client.common.transitioncontrol;

import jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail.ConfirmAlarmDetailCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail.BilSttnDetailCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlist.BilSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter.BilSttnListFilterCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlist.BkupAlarmGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter.BkupAlarmGenSttnListFilterCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlist.CommTrblGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlistfilter.CommTrblGenSttnListFilterCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlist.PowerfailGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlistfilter.PowerfailGenSttnListFilterCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlistfilter.TrblGenSttnListFilterCL;
// v2_2-18 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor.PowerfailMonitorCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist.PowerfailMonitorUpdBilListCL;
// v2_2-18 追加終了
import jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoDispCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoDispCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare.EquipStatCompareCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCL;
import jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlCL;
import jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconRemoteCtrlCL;
import jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest.SystemAlarmTestCL;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispAlarmCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispMultiCL;
import jp.co.ntt_f.ops.client.support.support.alarm.alarmsetuplist.AlarmSetupListCL;
// CWK2-0051PT2 追加行
import jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile.RelatedFileCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.scblexbizmonitortarget.ScBlExbizMonitorTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.scblmonitorouttarget.ScBlMonitorOutTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.scexbizmonitorouttarget.ScExbizMonitorOutTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfolist.SupportInfoListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosrchlist.SupportInfoSrchListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportoutofareainfolist.MonitorOutAreaMainSupportInfoListCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofbill.CustContactListOfBillCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofequip.CustContactListOfEquipCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.makercontactlist.MakerContactListCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.nttffecontactlist.NTTFFEContactListCL;


/**
 * <p>[概 要] 画面間遷移の制限判定データを保持します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/15 CWK2-0048PT2 対応。</p>
 * <p>[履 歴] 2006/06/28 CWK2-0019FC 対応。</p>
 * <p>[履 歴] 2006/07/07 CWK2-0051PT2 対応。</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 変更</p>
 * <p>[履 歴] 2007/03/22 CW22-0216SI 変更</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/15 和泉 龍 初版
 * @author 2006/06/28 相原 淳二 CWK2-0019FC 対応
 * @author 2006/07/07 西村 正英 CWK2-0051PT2 対応
 * @author 2007/01/16 原口 雅則 v2_2-18 変更。
 * @author 2007/03/22 金 鍾煥 CW22-0216SI 対応。
 */
final class TransitionInitialData {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TransitionInitialData.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面間遷移の制限判定データ。
     */
    private final Class[][] transitionData = {
        // 起動元画面クラス、起動先画面クラス、起動状態を管理するクラス
        // の順に設定します。
        // 以下の場合、データ初期化時に例外が発生します。
        // ・データにnullが存在する場合
        // ・起動元画面クラス、起動先画面クラスのペアで同一のものがある場合

        // 起動先画面：お客様連絡先一覧(ビル)
         // 警報確認詳細                   , お客様連絡先一覧(ビル)       , 1警報1画面
        {ConfirmAlarmDetailCL.class,         CustContactListOfBillCL.class, AlarmStatManage.class},
         // 故障発生状況一覧               , お客様連絡先一覧(ビル)       , 1警報1画面
        {TrblGenSttnListCL.class,            CustContactListOfBillCL.class, AlarmStatManage.class},
         // 故障発生状況一覧(フィルタ）    , お客様連絡先一覧(ビル)       , 1警報1画面
        {TrblGenSttnListFilterCL.class,      CustContactListOfBillCL.class, AlarmStatManage.class},
         // 停電発生状況一覧               , お客様連絡先一覧(ビル)       , 1警報1画面
        {PowerfailGenSttnListCL.class,       CustContactListOfBillCL.class, AlarmStatManage.class},
         // 停電発生状況一覧(フィルタ）    , お客様連絡先一覧(ビル)       , 1警報1画面
        {PowerfailGenSttnListFilterCL.class, CustContactListOfBillCL.class, AlarmStatManage.class},
         // 通信異常発生状況一覧           , お客様連絡先一覧(ビル)       , 1警報1画面
        {CommTrblGenSttnListCL.class,        CustContactListOfBillCL.class, AlarmStatManage.class},
         // 通信異常発生状況一覧(フィルタ）, お客様連絡先一覧(ビル)       , 1警報1画面
        {CommTrblGenSttnListFilterCL.class,  CustContactListOfBillCL.class, AlarmStatManage.class},
         // B系警報発生状況一覧            , お客様連絡先一覧(ビル)       , 1警報1画面
        {BkupAlarmGenSttnListCL.class,       CustContactListOfBillCL.class, AlarmStatManage.class},
         // B系警報発生状況一覧(フィルタ） , お客様連絡先一覧(ビル)       , 1警報1画面
        {BkupAlarmGenSttnListFilterCL.class, CustContactListOfBillCL.class, AlarmStatManage.class},
         // ビル状況詳細                   , お客様連絡先一覧(ビル)       , 1警報1画面
        {BilSttnDetailCL.class,              CustContactListOfBillCL.class, AlarmStatManage.class},
        // CW22-0216SI 追加開始
         // 停電監視画面                   , お客様連絡先一覧(ビル)       , 1警報1画面
        {PowerfailMonitorCL.class,           CustContactListOfBillCL.class, AlarmStatManage.class},
        // CW22-0216SI 追加終了
         // 対応情報詳細                   , お客様連絡先一覧(ビル)       , 起動元画面から1画面
        {SupportInfoCL.class,                CustContactListOfBillCL.class, FromCLStatManage.class},

        // 起動先画面：お客様連絡先一覧(設備)
         // 警報確認詳細                   , お客様連絡先一覧(設備)        , 1警報1画面
        {ConfirmAlarmDetailCL.class,         CustContactListOfEquipCL.class, AlarmStatManage.class},
         // 故障発生状況一覧               , お客様連絡先一覧(設備)        , 1警報1画面
        {TrblGenSttnListCL.class,            CustContactListOfEquipCL.class, AlarmStatManage.class},
         // 故障発生状況一覧(フィルタ）    , お客様連絡先一覧(設備)        , 1警報1画面
        {TrblGenSttnListFilterCL.class,      CustContactListOfEquipCL.class, AlarmStatManage.class},
         // 停電発生状況一覧               , お客様連絡先一覧(設備)        , 1警報1画面
        {PowerfailGenSttnListCL.class,       CustContactListOfEquipCL.class, AlarmStatManage.class},
         // 停電発生状況一覧(フィルタ）    , お客様連絡先一覧(設備)        , 1警報1画面
        {PowerfailGenSttnListFilterCL.class, CustContactListOfEquipCL.class, AlarmStatManage.class},
         // 通信異常発生状況一覧           , お客様連絡先一覧(設備)        , 1警報1画面
        {CommTrblGenSttnListCL.class,        CustContactListOfEquipCL.class, AlarmStatManage.class},
         // 通信異常発生状況一覧(フィルタ）, お客様連絡先一覧(設備)        , 1警報1画面
        {CommTrblGenSttnListFilterCL.class,  CustContactListOfEquipCL.class, AlarmStatManage.class},
         // B系警報発生状況一覧            , お客様連絡先一覧(設備)        , 1警報1画面
        {BkupAlarmGenSttnListCL.class,       CustContactListOfEquipCL.class, AlarmStatManage.class},
         // B系警報発生状況一覧(フィルタ） , お客様連絡先一覧(設備)        , 1警報1画面
        {BkupAlarmGenSttnListFilterCL.class, CustContactListOfEquipCL.class, AlarmStatManage.class},
         // ビル状況詳細                   , お客様連絡先一覧(設備)        , 1警報1画面
        {BilSttnDetailCL.class,              CustContactListOfEquipCL.class, AlarmStatManage.class},
         // 対応情報詳細                   , お客様連絡先一覧(設備)        , 起動元画面から1画面
        {SupportInfoCL.class,                CustContactListOfEquipCL.class, FromCLStatManage.class},

        // 起動先画面：NTT-F/FE連絡先一覧
         // 警報確認詳細                   , NTT-F/FE連絡先一覧       , 1警報1画面
        {ConfirmAlarmDetailCL.class,         NTTFFEContactListCL.class, AlarmStatManage.class},
         // 故障発生状況一覧               , NTT-F/FE連絡先一覧       , 1警報1画面
        {TrblGenSttnListCL.class,            NTTFFEContactListCL.class, AlarmStatManage.class},
         // 故障発生状況一覧(フィルタ）    , NTT-F/FE連絡先一覧       , 1警報1画面
        {TrblGenSttnListFilterCL.class,      NTTFFEContactListCL.class, AlarmStatManage.class},
         // 停電発生状況一覧               , NTT-F/FE連絡先一覧       , 1警報1画面
        {PowerfailGenSttnListCL.class,       NTTFFEContactListCL.class, AlarmStatManage.class},
         // 停電発生状況一覧(フィルタ）    , NTT-F/FE連絡先一覧       , 1警報1画面
        {PowerfailGenSttnListFilterCL.class, NTTFFEContactListCL.class, AlarmStatManage.class},
         // 通信異常発生状況一覧           , NTT-F/FE連絡先一覧       , 1警報1画面
        {CommTrblGenSttnListCL.class,        NTTFFEContactListCL.class, AlarmStatManage.class},
         // 通信異常発生状況一覧(フィルタ）, NTT-F/FE連絡先一覧       , 1警報1画面
        {CommTrblGenSttnListFilterCL.class,  NTTFFEContactListCL.class, AlarmStatManage.class},
         // B系警報発生状況一覧            , NTT-F/FE連絡先一覧       , 1警報1画面
        {BkupAlarmGenSttnListCL.class,       NTTFFEContactListCL.class, AlarmStatManage.class},
         // B系警報発生状況一覧(フィルタ） , NTT-F/FE連絡先一覧       , 1警報1画面
        {BkupAlarmGenSttnListFilterCL.class, NTTFFEContactListCL.class, AlarmStatManage.class},
         // ビル状況詳細                   , NTT-F/FE連絡先一覧       , 1警報1画面
        {BilSttnDetailCL.class,              NTTFFEContactListCL.class, AlarmStatManage.class},
        // CW22-0216SI 追加開始
         // 停電監視画面                   , NTT-F/FE連絡先一覧       , 1警報1画面
        {PowerfailMonitorCL.class,           NTTFFEContactListCL.class, AlarmStatManage.class},
        // CW22-0216SI 追加終了
         // 対応情報詳細                   , NTT-F/FE連絡先一覧       , 起動元画面から1画面
        {SupportInfoCL.class,                NTTFFEContactListCL.class, FromCLStatManage.class},

        // 起動先画面：電力会社連絡先一覧
         // 警報確認詳細                          , 電力会社連絡先一覧    , 1警報1画面
        {ConfirmAlarmDetailCL.class,                EPCContactListCL.class, AlarmStatManage.class},
         // 故障発生状況一覧                      , 電力会社連絡先一覧    , 1警報1画面
        {TrblGenSttnListCL.class,                   EPCContactListCL.class, AlarmStatManage.class},
         // 故障発生状況一覧(フィルタ）           , 電力会社連絡先一覧    , 1警報1画面
        {TrblGenSttnListFilterCL.class,             EPCContactListCL.class, AlarmStatManage.class},
         // 停電発生状況一覧                      , 電力会社連絡先一覧    , 1警報1画面
        {PowerfailGenSttnListCL.class,              EPCContactListCL.class, AlarmStatManage.class},
         // 停電発生状況一覧(フィルタ）           , 電力会社連絡先一覧    , 1警報1画面
        {PowerfailGenSttnListFilterCL.class,        EPCContactListCL.class, AlarmStatManage.class},
         // 通信異常発生状況一覧                  , 電力会社連絡先一覧    , 1警報1画面
        {CommTrblGenSttnListCL.class,               EPCContactListCL.class, AlarmStatManage.class},
         // 通信異常発生状況一覧(フィルタ）       , 電力会社連絡先一覧    , 1警報1画面
        {CommTrblGenSttnListFilterCL.class,         EPCContactListCL.class, AlarmStatManage.class},
         // B系警報発生状況一覧                   , 電力会社連絡先一覧    , 1警報1画面
        {BkupAlarmGenSttnListCL.class,              EPCContactListCL.class, AlarmStatManage.class},
         // B系警報発生状況一覧(フィルタ）        , 電力会社連絡先一覧    , 1警報1画面
        {BkupAlarmGenSttnListFilterCL.class,        EPCContactListCL.class, AlarmStatManage.class},
         // ビル状況詳細                          , 電力会社連絡先一覧    , 1警報1画面
        {BilSttnDetailCL.class,                     EPCContactListCL.class, AlarmStatManage.class},
        // CW22-0216SI 追加開始
         // 停電監視画面                          , 電力会社連絡先一覧       , 1警報1画面
        {PowerfailMonitorCL.class,                  EPCContactListCL.class, AlarmStatManage.class},
        // CW22-0216SI 追加終了
         // 対応情報詳細                          , 電力会社連絡先一覧    , 起動元画面から1画面
        {SupportInfoCL.class,                       EPCContactListCL.class, FromCLStatManage.class},
         // 対応情報一覧                          , 電力会社連絡先一覧    , 起動元画面から1画面
        {SupportInfoListCL.class,                   EPCContactListCL.class, FromCLStatManage.class},
         // 対応情報検索一覧                      , 電力会社連絡先一覧    , 起動元画面から1画面
        {SupportInfoSrchListCL.class,               EPCContactListCL.class, FromCLStatManage.class},
         // 監視対象エリア外重要対応情報一覧      , 電力会社連絡先一覧    , 起動元画面から1画面
        {MonitorOutAreaMainSupportInfoListCL.class, EPCContactListCL.class, FromCLStatManage.class},

        // 起動先画面：メーカ連絡先一覧
         // 警報確認詳細                   , メーカ連絡先一覧        , 1警報1画面
        {ConfirmAlarmDetailCL.class,         MakerContactListCL.class, AlarmStatManage.class},
         // 故障発生状況一覧               , メーカ連絡先一覧        , 1警報1画面
        {TrblGenSttnListCL.class,            MakerContactListCL.class, AlarmStatManage.class},
         // 故障発生状況一覧(フィルタ）    , メーカ連絡先一覧        , 1警報1画面
        {TrblGenSttnListFilterCL.class,      MakerContactListCL.class, AlarmStatManage.class},
         // 停電発生状況一覧               , メーカ連絡先一覧        , 1警報1画面
        {PowerfailGenSttnListCL.class,       MakerContactListCL.class, AlarmStatManage.class},
         // 停電発生状況一覧(フィルタ）    , メーカ連絡先一覧        , 1警報1画面
        {PowerfailGenSttnListFilterCL.class, MakerContactListCL.class, AlarmStatManage.class},
         // 通信異常発生状況一覧           , メーカ連絡先一覧        , 1警報1画面
        {CommTrblGenSttnListCL.class,        MakerContactListCL.class, AlarmStatManage.class},
         // 通信異常発生状況一覧(フィルタ）, メーカ連絡先一覧        , 1警報1画面
        {CommTrblGenSttnListFilterCL.class,  MakerContactListCL.class, AlarmStatManage.class},
         // B系警報発生状況一覧            , メーカ連絡先一覧        , 1警報1画面
        {BkupAlarmGenSttnListCL.class,       MakerContactListCL.class, AlarmStatManage.class},
         // B系警報発生状況一覧(フィルタ） , メーカ連絡先一覧        , 1警報1画面
        {BkupAlarmGenSttnListFilterCL.class, MakerContactListCL.class, AlarmStatManage.class},
         // ビル状況詳細                   , メーカ連絡先一覧        , 1警報1画面
        {BilSttnDetailCL.class,              MakerContactListCL.class, AlarmStatManage.class},
         // 対応情報詳細                   , メーカ連絡先一覧        , 1基本対応1画面
        {SupportInfoCL.class,                MakerContactListCL.class, SupportBasicStatManage.class},

        // 起動先画面：連絡先一覧
         // 警報確認詳細                   , 連絡先一覧         , 起動元画面から1画面
        {ConfirmAlarmDetailCL.class,         ContactListCL.class, FromCLStatManage.class},
         // 故障発生状況一覧               , 連絡先一覧         , 起動元画面から1画面
        {TrblGenSttnListCL.class,            ContactListCL.class, FromCLStatManage.class},
         // 故障発生状況一覧(フィルタ）    , 連絡先一覧         , 起動元画面から1画面
        {TrblGenSttnListFilterCL.class,      ContactListCL.class, FromCLStatManage.class},
         // 停電発生状況一覧               , 連絡先一覧         , 起動元画面から1画面
        {PowerfailGenSttnListCL.class,       ContactListCL.class, FromCLStatManage.class},
         // 停電発生状況一覧(フィルタ）    , 連絡先一覧         , 起動元画面から1画面
        {PowerfailGenSttnListFilterCL.class, ContactListCL.class, FromCLStatManage.class},
         // 通信異常発生状況一覧           , 連絡先一覧         , 起動元画面から1画面
        {CommTrblGenSttnListCL.class,        ContactListCL.class, FromCLStatManage.class},
         // 通信異常発生状況一覧(フィルタ）, 連絡先一覧         , 起動元画面から1画面
        {CommTrblGenSttnListFilterCL.class,  ContactListCL.class, FromCLStatManage.class},
         // B系警報発生状況一覧            , 連絡先一覧         , 起動元画面から1画面
        {BkupAlarmGenSttnListCL.class,       ContactListCL.class, FromCLStatManage.class},
         // B系警報発生状況一覧(フィルタ） , 連絡先一覧         , 起動元画面から1画面
        {BkupAlarmGenSttnListFilterCL.class, ContactListCL.class, FromCLStatManage.class},
         // ビル状況詳細                   , 連絡先一覧         , 起動元画面から1画面
        {BilSttnDetailCL.class,              ContactListCL.class, FromCLStatManage.class},
         // ビル状況一覧                   , 連絡先一覧         , 起動元画面から1画面
        {BilSttnListCL.class,                ContactListCL.class, FromCLStatManage.class},
         // ビル状況一覧（フィルタ）       , 連絡先一覧         , 起動元画面から1画面
        {BilSttnListFilterCL.class,          ContactListCL.class, FromCLStatManage.class},
         // 定間隔計測表示                 , 連絡先一覧         , 起動元画面から1画面
        {RegIntMeasDispCL.class,             ContactListCL.class, FromCLStatManage.class},
         // システム警報試験               , 連絡先一覧         , 起動元画面から1画面
        {SystemAlarmTestCL.class,            ContactListCL.class, FromCLStatManage.class},
         // 一般設備遠隔制御               , 連絡先一覧         , 起動元画面から1画面
        {GeneralEquipRemoteCtrlCL.class,     ContactListCL.class, FromCLStatManage.class},
         // ＭＡＣＳ空調遠隔制御画面       , 連絡先一覧         , 起動元画面から1画面
        {MACSAirconRemoteCtrlCL.class,       ContactListCL.class, FromCLStatManage.class},
         // 設備状態比較                   , 連絡先一覧         , 起動元画面から1画面
        {EquipStatCompareCL.class,           ContactListCL.class, FromCLStatManage.class},
         // 運転状態情報表示               , 連絡先一覧         , 起動元画面から1画面
        {OpeStatInfoDispCL.class,            ContactListCL.class, FromCLStatManage.class},
         // 診断情報表示                   , 連絡先一覧         , 起動元画面から1画面
        {CheckInfoDispCL.class,              ContactListCL.class, FromCLStatManage.class},
         // 対応情報詳細                   , 連絡先一覧         , 起動元画面から1画面
        {SupportInfoCL.class,                ContactListCL.class, FromCLStatManage.class},
         // お客様連絡先一覧(ビル）        , 連絡先一覧         , 起動元画面から1画面
        {CustContactListOfBillCL.class,      ContactListCL.class, FromCLStatManage.class},
         // お客様連絡先一覧(設備）        , 連絡先一覧         , 起動元画面から1画面
        {CustContactListOfEquipCL.class,     ContactListCL.class, FromCLStatManage.class},
         // NTT-F/FE連絡先一覧             , 連絡先一覧         , 起動元画面から1画面
        {NTTFFEContactListCL.class,          ContactListCL.class, FromCLStatManage.class},
         // メーカ連絡先一覧               , 連絡先一覧         , 起動元画面から1画面
        {MakerContactListCL.class,           ContactListCL.class, FromCLStatManage.class},
         // 電力会社連絡先一覧             , 連絡先一覧         , 起動元画面から1画面
        {EPCContactListCL.class,             ContactListCL.class, FromCLStatManage.class},
         // イベント履歴情報表示（警報）   , 連絡先一覧         , 起動元画面から1画面
        {EventHistoryDispAlarmCL.class,      ContactListCL.class, FromCLStatManage.class},
         // イベント履歴情報表示（複合）   , 連絡先一覧         , 起動元画面から1画面
        {EventHistoryDispMultiCL.class,      ContactListCL.class, FromCLStatManage.class},
        // CW22-0216SI 追加開始
         // 停電監視画面                   , 連絡先一覧       , 起動元画面から1画面
        {PowerfailMonitorCL.class,           ContactListCL.class, FromCLStatManage.class},
        // CW22-0216SI 追加終了

        // CWK2-0019 FC 修正開始
        // 起動先画面：対応情報変更（BL・業拡[監視対象]）
         // 対応情報一覧             , 対応情報変更（BL・業拡[監視対象]）, 1対応基本1画面
        {SupportInfoListCL.class,     ScBlExbizMonitorTarget1CL.class,  SupportBasicStatManage.class},
         // 対応情報検索一覧         , 対応情報変更（BL・業拡[監視対象]）, 1対応基本1画面
        {SupportInfoSrchListCL.class, ScBlExbizMonitorTarget1CL.class,  SupportBasicStatManage.class},

        // 起動先画面：対応情報変更（BL[監視対象外]）
         // 対応情報一覧             , 対応情報変更（BL[監視対象外]）    , 1対応基本1画面
        {SupportInfoListCL.class,     ScBlMonitorOutTarget1CL.class,    SupportBasicStatManage.class},
         // 対応情報検索一覧         , 対応情報変更（BL[監視対象外]）    , 1対応基本1画面
        {SupportInfoSrchListCL.class, ScBlMonitorOutTarget1CL.class,    SupportBasicStatManage.class},

        // 起動先画面：対応情報変更（業拡[監視対象外]）
         // 対応情報一覧             , 対応情報変更（業拡[監視対象外]）  , 1対応基本1画面
        {SupportInfoListCL.class,     ScExbizMonitorOutTarget1CL.class, SupportBasicStatManage.class},
         // 対応情報検索一覧         , 対応情報変更（業拡[監視対象外]    , 1対応基本1画面
        {SupportInfoSrchListCL.class, ScExbizMonitorOutTarget1CL.class, SupportBasicStatManage.class},
        // CWK2-0019 FC 修正終了

        // CWK2-0051PT2 追加開始
        // 起動先画面：関連ファイル
         // イベント履歴情報表示（複合） , 関連ファイル         , 起動元画面から1画面
        {EventHistoryDispMultiCL.class,    RelatedFileCL.class,   FromCLStatManage.class},
        // CWK2-0051PT2 追加終了

        // v2_2-18 追加開始
        // 起動先画面：停電監視更新ビル一覧
         // 停電監視                , 停電監視更新ビル一覧              , 起動元画面から１画面
        {PowerfailMonitorCL.class,    PowerfailMonitorUpdBilListCL.class, FromCLStatManage.class},
        // v2_2-18 追加終了

        // 起動先画面：アラーム設定一覧
         // 対応情報一覧             , アラーム設定一覧      , 1対応基本1画面
        {SupportInfoListCL.class,     AlarmSetupListCL.class, SupportBasicStatManage.class},
         // 対応情報検索一覧         , アラーム設定一覧      , 1対応基本1画面
        {SupportInfoSrchListCL.class, AlarmSetupListCL.class, SupportBasicStatManage.class},
         // 対応情報詳細             , アラーム設定一覧      , 1対応基本1画面
        {SupportInfoCL.class,         AlarmSetupListCL.class, SupportBasicStatManage.class}
    };

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private TransitionInitialData() {
    }

    /**
     * <p>[概 要] 画面間遷移の制限判定データを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面間遷移の制限判定データ
     */
    static final Class[][] getInitialData() {
        return new TransitionInitialData().transitionData;
    }
}

/*
 * $Log: TransitionInitialData.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
