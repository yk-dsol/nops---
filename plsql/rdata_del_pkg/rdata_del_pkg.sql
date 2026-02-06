/**
 * <p>[概 要] 履歴データ削除のストアドプロシージャ仕様部です。</p>
 * <p>[詳 細] パッケージに含めるオブジェクトのプログラム名と引数の定義となります。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Oracle9iR2</p>
 * <p>[履 歴] 2012/02/09 II-V1-5-2 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * ＠author　2012/02/09  轟　鉄也　初版
*/
CREATE OR REPLACE PACKAGE hispurge.rdata_del_pkg IS

  /* 履歴データ削除処理 */
  PROCEDURE rdata_del(i_v_ew_flg IN VARCHAR2, i_v_rdata_del_base_date IN VARCHAR2);

END rdata_del_pkg;
/
