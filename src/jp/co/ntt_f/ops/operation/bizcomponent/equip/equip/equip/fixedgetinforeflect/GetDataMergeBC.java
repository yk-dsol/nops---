package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

// CWK2-0161 PT2 追加行
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0161 PT2 追加行
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
//CWK2-0110 FC 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
// CWK2-0271 PT2 追加行
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0271 PT2 追加行
import jp.co.ntt_f.ops.common.constants.SouchiCondConstants;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.BusyoNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.CompanyNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserName;
import jp.co.ntt_f.ops.message.eis.node.DataReflectRequestBO;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.DataSaId;
import jp.co.ntt_f.ops.message.eis.node.items.DataSakuseiId;
import jp.co.ntt_f.ops.message.eis.node.items.DataSasbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.DataSatblId;
import jp.co.ntt_f.ops.message.eis.node.items.KansiIraiId;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipFunctionConstants;
// CWK2-0110 FC 追加終了
//CWK2-0161 PT2 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;

/**
 * <p>[概 要] 定期取得データ反映処理の差分のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/09 CWK2-0377 対応。
 *            2006/04/19 CWK2-0143 SI4 対応。
 *            2006/07/27 CWK2-0271 PT2 対応。
 *            2010/12/08 故障管理ID：0001231 対応</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 * @author 2006/04/19 鈴木 加奈 CWK2-0143 SI4 故障対応
 * @author 2006/05/23 広瀬 直之 CWK2-0110 FC 故障対応
 * @author 2006/06/16 広瀬 直之 CWK2-0161 PT2 故障対応
 * @author 2006/07/27 広瀬 直之 CWK2-0271 PT2 故障対応
 * @author 2010/12/08 方  頴慧 故障管理ID：0001231 対応
*/
public final class GetDataMergeBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetDataMergeBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(GetDataMergeBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分比較更新機能";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "GetDataMergeBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetDataMergeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        GetDataReflectMdbMessageBO req = (GetDataReflectMdbMessageBO)
        context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        DBConnection conn = null;
        DistrbGroupJudgeBO distrbBo = null;
        try {
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            distrbBo = (DistrbGroupJudgeBO) context.get(DistrbGroupJudgeBO.PARAM_KEY);

            if (distrbBo.isUntenTmBattNm()) {

                // 監視装置・設備対応(差分)
                mergeEsSotiSetubi(conn, req);

                //  CWK2-0271PT2 修正開始
                // 設備運転状態(差分)
                //doEsUntenTm(conn, req);
                doEUntenTm(conn, req);

                // 蓄電池名称(差分)
                doEsBattNm(conn, req);

                //// 設備運転状態
                //mergeEUntenTm(conn, req);
                //  CWK2-0271PT2 修正終了

                // 蓄電池名称
                mergeEBattNm(conn, req);
            }

            if (distrbBo.isKikibillTokuteiFlgSagyo()) {

                // 作業計画(差分)
                doEsSagyo(conn, req);

                // ビル(特定作業中フラグ)
                updateEKikibillTokuteiFlg(conn, req);

                // 作業計画登録処理
                insertESagyo(conn, req);
            }

            if (distrbBo.isSotiKyokyu()) {

                // 装置・供給先対応
                mergeEsSotiKyokyu(conn, req);
            }

            if (distrbBo.isKikibillGyksotiFlg()) {

                // CWK2-0161PT2 修正開始
                //// ビル(業拡装置有無フラグ)
                //updateEKikibillGyksotiFlg(conn, req);
                //
                //// ビル(業拡装置有無フラグ(SC))
                //updateEKikibillGyksotiSCFlg(conn, req);

                // 業拡装置有無フラグ更新
                updateGyoukakuFlg(conn, req);
                // CWK2-0161PT2 修正終了

            }

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    // CWK2-0161PT2 修正開始
    ///**
    // * <p>[概 要] ビル （業拡装置有無フラグ）を更新します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn データコネクション
    // * @param mdbBo 非同期処理データ変更要求電文オブジェクト
    // * @throws BusinessComponentException 業務ロジック実行に失敗した場合
    // * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    // * @throws SQLException データベースアクセスエラーの場合
    // */
    // private void updateEKikibillGyksotiFlg(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
    //      throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
    //
    //      // ビルEnの業拡装置有無フラグを更新(業拡本体装置情報経由)
    //      EKikibillUpdateGyksotiFlgDAO mergeDao = new EKikibillUpdateGyksotiFlgDAO();
    //      ArrayList list = (ArrayList)mergeDao.select(conn, mdbBo);
    //      int mCnt = 0;
    //
    //      if (!list.isEmpty()) {
    //          mCnt = mergeDao.update(conn, mdbBo);
    //      }
    //
    //      // ビルEnの業拡装置有無フラグを更新(資産管理会社、監視装置経由)
    //      EKikibillUpdateGyoukakuFlgDAO updDao = new EKikibillUpdateGyoukakuFlgDAO();
    //      ArrayList listSk = (ArrayList) updDao.select(conn, mdbBo);
    //      int uCnt = 0;
    //
    //      if (!listSk.isEmpty()) {
    //          uCnt = updDao.update(conn, mdbBo);
    //      }
    //
    //      for (int i = 0; i < listSk.size(); i++) {
    //          String billId = (String) listSk.get(i);
    //          if (!list.contains(billId)) {
    //              list.add(billId);
    //          }
    //      }
    //      for (int i = 0; i < list.size(); i++) {
    //          DataCreateNoticeDetailBO detail = new DataCreateNoticeDetailBO();
    //          detail.setUpdFileNm("E_KIKIBILL");
    //          detail.setDataTargetId((String)list.get(i));
    //          detail.setDataMakingFlag("2");
    //          mdbBo.getKansiNoticelist().add(detail);
    //          mdbBo.setKansiNoticeFlg(true);
    //      }
    //
    //      if (MHH.isDebug()) {
    //          MHH.debug("◇ビル(業拡装置有無フラグ)◇マージ件数 = " + mCnt);
    //          MHH.debug("◇ビル(業拡装置有無フラグ)◇更新件数 = " + uCnt);
    //      }
    // }

    ///**
    // * <p>[概 要] ビル （業拡装置有無フラグ(SC)）を更新します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn データコネクション
    // * @param mdbBo 非同期処理データ変更要求電文オブジェクト
    // * @throws BusinessComponentException 業務ロジック実行に失敗した場合
    // * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    // * @throws SQLException データベースアクセスエラーの場合
    // */
    // private void updateEKikibillGyksotiSCFlg(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
    //      throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
    //
    //      // ビルEnの業拡装置有無フラグを更新(サービスセンタ経由)
    //      EKikibillUpdateGyksotiFlgSCDAO mergeDao = new EKikibillUpdateGyksotiFlgSCDAO();
    //      ArrayList list = (ArrayList)mergeDao.select(conn, mdbBo);
    //      int mCnt = 0;
    //
    //      if (!list.isEmpty()) {
    //          mCnt = mergeDao.update(conn, mdbBo);
    //      }
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("◇ビル(業拡装置有無フラグ(SC))◇マージ件数 = " + mCnt);
    //    }
    // }

    /**
     * <p>[概 要] ビルの業拡装置有無フラグを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void updateGyoukakuFlg(DBConnection conn, GetDataReflectMdbMessageBO mdbBo) throws SQLException {

        String userId = mdbBo.getUserId();

        // 業拡装置有無フラグ更新1(業拡本体装置情報経由)
        EKikibillUpdateGyksotiFlgDAO updDao1 = new EKikibillUpdateGyksotiFlgDAO();
        int cnt1 = 0;

        ArrayList list1 = (ArrayList) updDao1.select(conn, mdbBo);
        if (!list1.isEmpty()) {
            cnt1 = updDao1.update(conn, mdbBo);
        }

        // 業拡装置有無フラグ更新2(資産管理会社、監視装置経由)
        EKikibillUpdateGyoukakuFlgDAO updDao2 = new EKikibillUpdateGyoukakuFlgDAO();
        int cnt2 = 0;

        ArrayList list2 = (ArrayList) updDao2.select(conn, mdbBo);
        if (!list2.isEmpty()) {
            cnt2 = updDao2.update(conn, mdbBo);
        }

        // 業拡装置有無フラグ更新3(サービスセンタ経由)
        EKikibillUpdateGyksotiFlgSCDAO updDao3 = new EKikibillUpdateGyksotiFlgSCDAO();
        int cnt3 = 0;

        ArrayList list3 = (ArrayList)updDao3.select(conn, mdbBo);
        if (!list3.isEmpty()) {
            cnt3 = updDao3.update(conn, mdbBo);
        }

        // 業拡装置有無フラグ更新4(業拡装置有⇒業拡装置無)
        GyoukakuBillListGetDAO selDao = new GyoukakuBillListGetDAO(userId);
        int cnt4 = 0;

        ArrayList list4 = (ArrayList) selDao.select(conn, mdbBo);
        for (int i = 0; i < list4.size(); i++) {

            EKikibillBO row = (EKikibillBO) list4.get(i);
            boolean exist = false;

            row.setEigyoCd(mdbBo.getEigyoCd());

            // 業拡本体装置情報経由
            GyoukakuTwGyksotiCountDAO cntDao1 = new GyoukakuTwGyksotiCountDAO(userId);
            exist = countToBoolAdapter(conn, cntDao1, row);
            if (exist) {
                continue;
            }

            // 資産管理会社経由
            GyoukakuSisnkaiGykCountDAO cntDao2 = new GyoukakuSisnkaiGykCountDAO(userId);
            exist = countToBoolAdapter(conn, cntDao2, row);
            if (exist) {
                continue;
            }

            // サービスセンタ経由
            GyoukakuScGykknsCountDAO cntDao3 = new GyoukakuScGykknsCountDAO(userId);
            exist = countToBoolAdapter(conn, cntDao3, row);
            if (exist) {
                continue;
            }

            GyoukakuFlgOffUpdateDAO updDao4 = new GyoukakuFlgOffUpdateDAO(userId);
            cnt4 = cnt4 + updDao4.update(conn, row);
        }

        if (MHH.isDebug()) {
            String log = "◇業拡装置有無フラグ更新 ◇県域支店=";
            log = log + mdbBo.getEigyoCd() + ", ";
            log = log + "【0⇒1】業拡本体装置情報経由=" + cnt1 + ", ";
            log = log + "資産管理会社経由=" + cnt2 + ", ";
            log = log + "サービスセンタ経由=" + cnt3 + ", ";
            log = log + "【1⇒0】=" + cnt4;
            MHH.debug(log);
        }

    }

    /**
     * <p>[概 要] SELECT COUNT～文のDAOよりレコードの有無を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dao 具象データアクセスオブジェクト
     * @param bo 非同期処理データ変更要求電文オブジェクト
     * @return 存在しない(ゼロ件)の場合 false, 存在する場合 true
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean countToBoolAdapter(DBConnection conn, AbstractSelectDAO dao, IBusinessObject bo)
        throws SQLException {

        ArrayList list = (ArrayList) dao.select(conn, bo);
        if (list.size() > 0) {
            long cnt = ((BigDecimal) list.get(0)).longValue();
            if (cnt > 0L) {
                return true;
            }
        }
        return false;
    }
    // CWK2-0161PT2 修正終了

  /**
   * <p>[概 要] ビル(特定作業中フラグ)を更新します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * <p>[履 歴] 2006/04/19 CWK2-0143 対応。
   * @param conn データコネクション
   * @param mdbBo 非同期処理データ変更要求電文オブジェクト
   * @throws BusinessComponentException 業務ロジック実行に失敗した場合
   * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
   * @throws SQLException データベースアクセスエラーの場合
   */
   private void updateEKikibillTokuteiFlg(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        EKikibillUpdateTokuteiFlgDAO mergeDao = new EKikibillUpdateTokuteiFlgDAO();
        ArrayList list = (ArrayList)mergeDao.select(conn, mdbBo);
        int count = 0;

        if (!list.isEmpty()) {
            count = mergeDao.update(conn, mdbBo);
        }

        for (int i = 0; i < list.size(); i++) {
            DataCreateNoticeDetailBO detail = new DataCreateNoticeDetailBO();
            detail.setUpdFileNm("E_KIKIBILL");
            detail.setDataTargetId((String)list.get(i));
            detail.setDataMakingFlag("2");
            mdbBo.getKansiNoticelist().add(detail);
            mdbBo.setKansiNoticeFlg(true);
        }

        if (MHH.isDebug()) {
            MHH.debug("◇ビル(特定作業中フラグ)◇更新件数 = " + count);
        }

        // CWK2-0143 SI4 追加開始
        EKikibillUpdateTokuteiFlgToOffDAO updOffDao = new EKikibillUpdateTokuteiFlgToOffDAO();
        ArrayList offLockList = (ArrayList)updOffDao.select(conn, mdbBo);
        int offCount = 0;

        if (!offLockList.isEmpty()) {
            offCount = updOffDao.update(conn, mdbBo);
        }

        if (MHH.isDebug()) {
            MHH.debug("◇ビル(特定作業中フラグ無し)◇更新件数 = " + offCount);
        }
        // CWK2-0143 SI4 追加終了
   }

  /**
   * <p>[概 要] 装置・供給先対応を差分更新します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * <p>[履 歴] 2010/12/08 故障管理ID：0001231 修正。</p>
   * @param conn データコネクション
   * @param mdbBo 非同期処理データ変更要求電文オブジェクト
   * @throws BusinessComponentException 業務ロジック実行に失敗した場合
   * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
   * @throws SQLException データベースアクセスエラーの場合
   */
   private void mergeEsSotiKyokyu(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

       ESotiKyokyuMerageDAO mergeDao = new ESotiKyokyuMerageDAO(mdbBo.getUserId());
       int count = mergeDao.update(conn, mdbBo, false);

       // 故障管理ID：0001231 修正開始
       if (MHH.isDebug()) {
           MHH.debug("◇装置・供給先対応◇マージ件数 = " + count);
       }
       //設備管理ＤＢの装置・供給先対応テーブルからレコードが削除されていた場合、
       //設備監視ＤＢの装置・供給先対応テーブルから同一のレコードを削除する。
       ESotiKyokyuDeleteDAO delDao = new ESotiKyokyuDeleteDAO(mdbBo.getUserId());
       // 装置・供給先対応削除の件数を取得
       int delecnt = delDao.delete(conn, mdbBo);

       if (MHH.isDebug()) {
           MHH.debug("◇装置・供給先対応◇削除件数 = " + delecnt);
       }
       // 装置・供給先対応更新・追加件数+削除件数
       count = count + delecnt;
       // 故障管理ID：0001231 修正終了

       if (count > 0) {
           DataCreateNoticeDetailBO detail = new DataCreateNoticeDetailBO();
           detail.setUpdFileNm("E_SOTI_KYOKYU");

           detail.setDataMakingFlag("2");
           mdbBo.getOutaiNoticelist().add(detail);
           mdbBo.setOutaiNoticeflg(true);

       }
       // 故障管理ID：0001231 削除開始
       //if (MHH.isDebug()) {
       //    MHH.debug("◇装置・供給先対応◇マージ件数 = " + count);
       //}
       // 故障管理ID：0001231 削除終了
   }

   /**
    * <p>[概 要] 監視装置・設備対応(差分)をマージします。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param conn データコネクション
    * @param mdbBo 非同期処理データ変更要求電文オブジェクト
    * @throws BusinessComponentException 業務ロジック実行に失敗した場合
    * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    * @throws SQLException データベースアクセスエラーの場合
    */
    private void mergeEsSotiSetubi(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
         throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ESotiSetubiMerageDAO mergeDao = new ESotiSetubiMerageDAO(mdbBo.getUserId());
        int count = mergeDao.update(conn, mdbBo, false);

        if (MHH.isDebug()) {
            MHH.debug("◇監視装置・設備対応(差分)◇マージ件数 = " + count);
        }
    }

    // CWK2-0271PT2 修正開始
    ///**
    // * <p>[概 要] 設備運転状態(差分)をマージします。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn データコネクション
    // * @param mdbBo 非同期処理データ変更要求電文オブジェクト
    // * @throws BusinessComponentException 業務ロジック実行に失敗した場合
    // * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    // * @throws SQLException データベースアクセスエラーの場合
    // */
    //public void doEsUntenTm(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
    //       throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
    //
    //    String userId = mdbBo.getUserId();
    //
    //    // ＷＫ装置・エンジン情報の検索
    //    TwSotiEngineSelectFixedDAO twSotiEngineSelDao = new TwSotiEngineSelectFixedDAO(userId);
    //    ArrayList listSotiEngine = (ArrayList)twSotiEngineSelDao.select(conn, mdbBo);
    //
    //    if (!listSotiEngine.isEmpty()) {
    //        for (int i = 0; i < listSotiEngine.size(); i++) {
    //
    //            EsUntenTmBO row = (EsUntenTmBO)listSotiEngine.get(i);
    //            row.setUserId(mdbBo.getUserId());                   // 作成要求者ＩＤ
    //
    //            if (MHH.isDebug()) {
    //                MHH.debug("◇ＷＫ装置・エンジン情報 検索◇カウンタ = " + (i + 1)
    //                                + ", 監視設備ID = " + row.getCKansiId()
    //                                + ", 運転可能時間 = " + row.getCRunTm());
    //            }
    //
    //            // 設備運転状態 更新A
    //            EUntenTmUpdateAFixedDAO eUntenTmUpdADao = new EUntenTmUpdateAFixedDAO(userId);
    //            int count = eUntenTmUpdADao.update(conn, row, true);
    //            if (MHH.isDebug()) {
    //                MHH.debug("◇設備運転状態(監視)◇更新A件数 = " + count);
    //            }
    //
    //        }
    //    }
    //
    //    // ＷＫ耐用保持時間管理の検索
    //    TwHojiKanriSelectFixedDAO hojiKanriSelDao = new TwHojiKanriSelectFixedDAO(userId);
    //    ArrayList hojiKanriList = (ArrayList)hojiKanriSelDao.select(conn, mdbBo);
    //
    //    if (!hojiKanriList.isEmpty()) {
    //        for (int i = 0; i < hojiKanriList.size(); i++) {
    //
    //            EsUntenTmBO row = (EsUntenTmBO)hojiKanriList.get(i);
    //            row.setUserId(mdbBo.getUserId());                   // 作成要求者ＩＤ
    //
    //            if (MHH.isDebug()) {
    //                MHH.debug("◇ＷＫ耐用保持時間管理 検索◇カウンタ = " + (i + 1)
    //                                + ", 監視設備ID = " + row.getCKansiId()
    //                                + ", 運転可能時間 = " + row.getCRunTm());
    //            }
    //
    //            // 設備運転状態 更新B
    //            EUntenTmUpdateBFixedDAO eUntenTmUpdBDao = new EUntenTmUpdateBFixedDAO(userId);
    //            int count = eUntenTmUpdBDao.update(conn, row, true);
    //            if (MHH.isDebug()) {
    //                MHH.debug("◇設備運転状態(監視)◇更新B件数 = " + count);
    //            }
    //        }
    //    }
    //    // CWK2-0110 FC 追加開始
    //    ArrayList mixList = new ArrayList();
    //    mixList.addAll(listSotiEngine);
    //    mixList.addAll(hojiKanriList);
    //    dataSaEventIns(conn, mixList);
    //    // CWK2-0110 FC 追加終了
    //}
    /**
     * <p>[概 要] 設備運転状態を反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEUntenTm(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
           throws SQLException {

        String userId = mdbBo.getUserId();
        ArrayList loadList = new ArrayList();

        // 処理対象の検索(エンジン E00)
        EUntenTmEngProcTargetSelectDAO engSelDao = new EUntenTmEngProcTargetSelectDAO(userId);
        ArrayList engList = (ArrayList) engSelDao.select(conn, mdbBo);

        for (int i = 0; i < engList.size(); i++) {

            EUntenTmBO row = (EUntenTmBO) engList.get(i);
            row.setEngbatsbtCd(EngBatSbtCdConstants.ENGINE);
            String sotiId = row.getSotiId();

            // 運転可能初期時間（分）更新
            EUntenTmUntenImTmUpdateDAO updDao = new EUntenTmUntenImTmUpdateDAO(userId);
            int count = updDao.update(conn, row, true);
            if (count > 0) {
                loadList.add(sotiId);
            }

        }

        // 処理対象の検索(蓄電池 B48/B00)
        EUntenTmBattProcTargetSelectDAO battSelDao = new EUntenTmBattProcTargetSelectDAO(userId);
        ArrayList battList = (ArrayList) battSelDao.select(conn, mdbBo);

        for (int i = 0; i < battList.size(); i++) {

            EUntenTmBO row = (EUntenTmBO) battList.get(i);
            String sotiId = row.getSotiId();

            // 運転可能初期時間（分）（新）取得
            EUntenTmUntenImTmNewSelectDAO newDao = new EUntenTmUntenImTmNewSelectDAO(userId);
            ArrayList newList = (ArrayList) newDao.select(conn, row);

            if (newList.size() == 0) {

                // 設備運転状態（蓄電池）削除
                EUntenTmBattDeleteDAO delDao = new EUntenTmBattDeleteDAO(userId);
                int count = delDao.delete(conn, row);
                if (count > 0) {
                    loadList.add(sotiId);
                }
                continue;

            }

            EUntenTmBO newRow = (EUntenTmBO) newList.get(0);

            // 運転可能初期時間（分）（旧）取得
            EUntenTmUntenImTmOldSelectDAO oldDao = new EUntenTmUntenImTmOldSelectDAO(userId);
            ArrayList oldList = (ArrayList) oldDao.select(conn, row);

            if (oldList.size() == 0) {

                newRow.setSotiId(row.getSotiId());
                newRow.setBillId(row.getBillId());
                newRow.setSouchiCond(SouchiCondConstants.STOP);
                newRow.setUntenDt(null);
                newRow.setRecUpdateId(EquipConstants.REC_UPDATE_ID);

                // 設備運転状態（蓄電池）追加
                EUntenTmInsertDAO insDao = new EUntenTmInsertDAO(userId);
                insDao.insert(conn, newRow);
                loadList.add(sotiId);
                continue;
            }

            EUntenTmBO oldRow = (EUntenTmBO) oldList.get(0);

            if (newRow.getEngbatsbtCd().equals(oldRow.getEngbatsbtCd())) {

                if (newRow.getUntenImTm() == oldRow.getUntenImTm()) {

                    continue;

                } else {

                    newRow.setSotiId(row.getSotiId());
                    newRow.setRecUpdateId(EquipConstants.REC_UPDATE_ID);

                    // 運転可能初期時間（分）更新
                    EUntenTmUntenImTmUpdateDAO updDao = new EUntenTmUntenImTmUpdateDAO(userId);
                    int count = updDao.update(conn, newRow, true);
                    if (count > 0) {
                        loadList.add(sotiId);
                    }
                    continue;

                }
            } else {

                // 設備運転状態（蓄電池）削除
                EUntenTmBattDeleteDAO delDao = new EUntenTmBattDeleteDAO(userId);
                int count = delDao.delete(conn, row);

                // 設備運転状態（蓄電池）追加
                newRow.setSotiId(row.getSotiId());
                newRow.setBillId(row.getBillId());
                newRow.setSouchiCond(SouchiCondConstants.STOP);
                newRow.setUntenDt(null);
                newRow.setRecUpdateId(EquipConstants.REC_UPDATE_ID);

                EUntenTmInsertDAO insDao = new EUntenTmInsertDAO(userId);
                count += insDao.insert(conn, newRow);

                if (count > 0) {
                    loadList.add(sotiId);
                }
                continue;

            }
        }

        dataSaEventIns(conn, loadList);

    }
    // CWK2-0271PT2 修正終了

    // CWK2-0110 FC 追加開始
    /**
     * <p>[概 要] データ反映更新イベントテーブルの登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mixList 設備運転状態(エンジン・蓄電池)更新対象リスト
     * @throws SQLException データベースエラーが発生した場合
     */
    private void dataSaEventIns(DBConnection conn, ArrayList mixList)
        throws SQLException {

        if (mixList.size() == 0) {
            return;
        }

        BusinessComponentContext context = getBusinessComponentContext();
        GetDataReflectMdbMessageBO reqBo = (GetDataReflectMdbMessageBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        long dataSaId = OracleSequenceGenerator.nextLongValue(conn, "A_DATA_SA_ID_SEQ");
        long kansiIraiId  = OracleSequenceGenerator.nextLongValue(conn, "A_KANSI_IRAI_ID_SEQ");
        long dataSakuseiId = NullValueConstants.LONG_NULL;

        // データ反映依頼電文
        DataReflectRequestBO sendBo = new DataReflectRequestBO();
        DataReflectRequestGroupList dataGroupList = new DataReflectRequestGroupList();
        // 共通ヘッダー部
        sendBo.setEisMessageId(DataReflectRequestBO.MESSAGE_ID);                                    // 電文ID
        sendBo.setOpcSbtCd(new OpcSbtCd(reqBo.getOpcSbtCd()));                                      // 東西OPC識別CD
        sendBo.setEisUserId(new EisUserId(reqBo.getUserId()));                                      // ユーザID
        sendBo.setPersonalUserId(new EisUserId(reqBo.getUserId()));                                 // 個人ユーザID
        sendBo.setPersonalUserName(new UserName(""));                                               // 個人氏名（漢字）
        sendBo.setCompanyNm(new CompanyNm(reqBo.getCompanyNm()));                                   // 会社
        sendBo.setBusyoNm(new BusyoNm(reqBo.getBusyoNm()));                                         // 部署
        sendBo.setSenderFunctionId(new SenderFunctionId(EquipFunctionConstants.FUNCTION_ID));       // 送信元機能ID
        sendBo.setSenderFunctionName(new SenderFunctionName(EquipFunctionConstants.FUNCTION_NM));   // 送信元機能名
        // 個別データ部
        sendBo.setKansiRequestId(new KansiIraiId(kansiIraiId));

        for (int i = 0; i < mixList.size(); i++) {
            dataSakuseiId = OracleSequenceGenerator.nextLongValue(conn, "A_DATA_SAKUSEI_ID_SEQ");
            int dataSasbtCd = DataSasbtCdConstants.NTRL_EN;
            // CWK2-0271PT2 修正開始
            //EsUntenTmBO row = (EsUntenTmBO) mixList.get(i);
            String sotiId = (String) mixList.get(i);
            // CWK2-0271PT2 修正終了

            // データ反映更新イベントの登録
            DataReflectUpdEventInsertBO bo = new DataReflectUpdEventInsertBO();
            bo.setDataSakuseiId(dataSakuseiId);                 // データ作成要求管理ID
            bo.setDataSaId(dataSaId);                           // データ作成要求ID
            bo.setKansiIraiId(kansiIraiId);                     // 監視依頼ID
            bo.setDataSasbtCd(dataSasbtCd);                     // データ作成識別CD
            // CWK2-0271PT2 修正開始
            bo.setDataSatblId(sotiId);                          // データ作成対象ID
            // CWK2-0271PT2 修正終了
            bo.setRecUpdateId(EquipConstants.REC_UPDATE_ID);    // レコード更新者
            bo.setUserId(reqBo.getUserId());

            DataReflectUpdEventInsertDAO dao = new DataReflectUpdEventInsertDAO(reqBo.getUserId());
            dao.insert(conn, bo);

            // データ反映依頼電文作成
            DataReflectRequestGroup dataGroup = new DataReflectRequestGroup();
            dataGroup.setDataSakuseiId(new DataSakuseiId(dataSakuseiId));
            dataGroup.setDataSaId(new DataSaId(dataSaId));
            dataGroup.setDataSasbtCd(new DataSasbtCd(dataSasbtCd));
            // CWK2-0271PT2 修正開始
            dataGroup.setDataSatblId(new DataSatblId(sotiId));
            // CWK2-0271PT2 修正終了
            dataGroupList.add(dataGroup);
        }
        sendBo.setGroupList(dataGroupList);
        context.put(DataReflectRequestBO.MESSAGE_ID.toString(), sendBo);
    }
    // CWK2-0110 FC 追加終了

    /**
     * <p>[概 要] 蓄電池名称(差分)を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsBattNm(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        EsBattNmInsertFixedDAO battNmInsDao = new EsBattNmInsertFixedDAO(mdbBo.getUserId());
        int count = battNmInsDao.insert(conn, mdbBo);

        if (MHH.isDebug()) {
            MHH.debug("◇蓄電池名称(差分)◇登録件数 = " + count);
        }
    }

    /**
     * <p>[概 要] 作業計画(差分)を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsSagyo(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        EsSagyoInsertFixedDAO sagyoInsDao = new EsSagyoInsertFixedDAO(mdbBo.getUserId());
        int count = sagyoInsDao.insert(conn, mdbBo);

        if (MHH.isDebug()) {
            MHH.debug("◇作業計画(差分)◇登録件数 = " + count);
        }
    }

    // CWK2-0271PT2 削除開始

    ///**
    // * <p>[概 要] 設備運転状態を削除・マージします。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] マージ処理は削除されました。</p>
    // * @param conn データコネクション
    // * @param mdbBo 非同期処理データ変更要求電文オブジェクト
    // * @throws BusinessComponentException 業務ロジック実行に失敗した場合
    // * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
    // * @throws SQLException データベースアクセスエラーの場合
    // */
    //public void mergeEUntenTm(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
    //        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
    //
    //    EUntenTmDeleteDAO delDao = new EUntenTmDeleteDAO(mdbBo.getUserId());
    //    int delCount = delDao.delete(conn, mdbBo);
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("◇設備運転状態◇削除件数 = " + delCount);
    //    }
    //}

    // CWK2-0271PT2 削除終了

    /**
     * <p>[概 要] 蓄電池名称を削除・マージします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void mergeEBattNm(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 蓄電池名称(削除)
        EBattNmDeleteFixedDAO deleteDao = new EBattNmDeleteFixedDAO(mdbBo.getUserId());
        int count = deleteDao.delete(conn, mdbBo);

        if (MHH.isDebug()) {
            MHH.debug("◇蓄電池名称◇削除件数 = " + count);
        }

        // 蓄電池名称(マージ)
        EBattNmUpdateFixedDAO mergeDao = new EBattNmUpdateFixedDAO(mdbBo.getUserId());
        count = mergeDao.update(conn, mdbBo, false);

        if (MHH.isDebug()) {
            MHH.debug("◇蓄電池名称◇マージ件数 = " + count);
        }
    }

    /**
     * <p>[概 要] 作業計画を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insertESagyo(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        ESagyoInsertFixedDAO insertDao = new ESagyoInsertFixedDAO(mdbBo.getUserId());
        int count = insertDao.insert(conn, mdbBo);

        if (MHH.isDebug()) {
            MHH.debug("◇作業計画◇登録件数 = " + count);
        }
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: GetDataMergeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
